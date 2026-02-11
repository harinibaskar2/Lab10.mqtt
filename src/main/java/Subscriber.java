import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/**
 * An MQTT client subscribing to topics.
 *
 * @author javiergs
 * @version 2.0
 */
public class Subscriber implements Runnable, MqttCallback {
	
	private String broker;
	private String[] topics;
	
	public Subscriber(String brokerUrl, String[] topics) {
		this.broker = brokerUrl;
		this.topics = topics;
	}
	
	@Override
	public void run() {
		MqttClient client = null;
		try {
			// 1. generate a unique clientID and connect to broker
			String clientId = MqttClient.generateClientId();
			client = new MqttClient(broker, clientId);
			client.setCallback(this);
			client.connect();
			System.out.println("📥 Connected to broker: " + broker);
			// 2. subscribe to only one of the topics with QoS=2
			for (String topic : topics) {
				client.subscribe(topic, 2);
				System.out.println("📥 Subscribed to topic: " + topic);
			}
			// 3. keep the client running to listen for messages
			while (true) {
				Thread.sleep(1000);
			}
		} catch (MqttException e) {
			System.out.println("📥 MQTT error: " + e.getMessage());
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} 
	}
	
	@Override
	public void connectionLost(Throwable cause) {
		System.out.println("📥 Connection to broker lost: " + cause.getMessage());
	}
	
	@Override
	public void messageArrived(String topic, MqttMessage message) {
		String payload = new String(message.getPayload());
		System.out.println("📥 Delivery :: " + "[" + topic + " : " + message.getQos() + "] :: " + payload);

		String[] parts = payload.split(",");
		if (parts.length != 3) return;

		String color = parts[0];
		int x = Integer.parseInt(parts[1]);
		int y = Integer.parseInt(parts[2]);

		Blackboard bb = Blackboard.getInstance();
		if (color.equals("RED")) {
			bb.setRed(x, y);
		} else if (color.equals("BLUE")) {
			bb.setBlue(x, y);
		}
	}
	
	@Override
	public void deliveryComplete(IMqttDeliveryToken token) {
		
	}
	
}