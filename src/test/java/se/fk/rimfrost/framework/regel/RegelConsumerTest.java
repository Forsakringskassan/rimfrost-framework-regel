package se.fk.rimfrost.framework.regel;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import se.fk.rimfrost.framework.regel.presentation.kafka.RegelMessageHandler;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static se.fk.rimfrost.framework.regel.RegelKafkaConnector.regelRequestsChannel;
import static se.fk.rimfrost.framework.regel.RegelTestData.newRegelRequestMessagePayload;

@QuarkusTest
public class RegelConsumerTest extends RegelTestBase
{
   @InjectMock
   RegelMessageHandler regelMessageHandler;

   @BeforeEach
   public void regelResetState()
   {
      super.regelResetState();
   }

   @Test
   @DisplayName("FRALL-FR-01.1, FRALL-FR-01.2, FRALL-FR-07.1: Inkommande regelförfrågan på Kafka-kanalen delegeras till meddelandehanteraren med handlaggningInstanceBaseUrl")
   public void regel_consumer_should_call_regel_message_handler_on_incoming_request() throws InterruptedException
   {
      var handlaggningId = UUID.randomUUID().toString();
      var instanceBaseUrl = UUID.randomUUID().toString();
      var expectedPayload = newRegelRequestMessagePayload(handlaggningId, RegelTestData.DEFAULT_AKTIVITET_ID,
            regelRequestsChannel, instanceBaseUrl);
      regelKafkaConnector.sendRegelRequest(instanceBaseUrl, handlaggningId);
      TimeUnit.SECONDS.sleep(1);
      Mockito.verify(regelMessageHandler, Mockito.times(1)).consumeRegelRequest(expectedPayload);
   }
}
