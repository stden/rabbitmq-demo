package rabbitmq;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeoutException;

public class Producer {
  private static String QUEUE = "MyFirstQueue";

  public static void main(String[] args) throws IOException, TimeoutException {
    ConnectionFactory factory = new ConnectionFactory();
    factory.setHost("localhost");
    try (Connection connection = factory.newConnection();
         Channel channel = connection.createChannel()) {
      channel.queueDeclare(QUEUE, false, false, false, null);

      String message = "";
      do {
        //Scanner input = new Scanner(System.in);
        for (int i = 1; i <= 1000; i++) {
          message = "Hello World " + i + " " + UUID.randomUUID();
          System.out.println("Sending message: " + message);
          //System.out.println("Enter message: ");
          //message = input.nextLine();
          String exchange = "Denis";
          channel.basicPublish(exchange, QUEUE, null, message.getBytes());
        }
      } while (!message.equalsIgnoreCase("Quit"));
    }
  }
}
