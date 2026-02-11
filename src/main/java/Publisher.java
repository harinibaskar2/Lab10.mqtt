import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/**
 * An MQTT client publishing to topics.
 *
 * @author javiergs
 * @version 2.0
 */
public class Publisher implements Runnable {
	
	private String broker;
	private String[] topics;

	private MqttClient client;
	
	public Publisher(String brokerUrl, String[] topics) {
		this.broker = brokerUrl;
		this.topics = topics;
	}
	
	@Override
	public void run() {
		try {
			String clientId = MqttClient.generateClientId();
			client = new MqttClient(broker, clientId);
			client.connect();
			System.out.println("↗️ Connected to broker: " + broker);
			
			
			while (true) {
				Thread.sleep(1000);
			}
			
		} catch (MqttException e) {
			System.out.println("↗️ MQTT error: " + e.getMessage());
			e.printStackTrace();
		} catch (InterruptedException e) {
			System.out.println("↗️ Demo interrupted.");
			Thread.currentThread().interrupt();
		} 
	}

	public void sendMove(String topic, String color, int x, int y) {
		try {
			if (client == null || !client.isConnected())
				return;

			// "Red,X,Y" - like he said in lab on the board
			String content = color + "," + x + "," + y;
			MqttMessage message = new MqttMessage(content.getBytes());
			message.setQos(2);

			client.publish(topic, message);
			System.out.println("↗️ published to " + topic + ": " + content);
		} catch (MqttException e) {
			System.out.println("↗️ Publish error: " + e.getMessage());
		}
	}
	
}