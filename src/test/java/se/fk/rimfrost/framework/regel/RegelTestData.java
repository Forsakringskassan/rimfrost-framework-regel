package se.fk.rimfrost.framework.regel;

import static se.fk.rimfrost.framework.regel.RegelKafkaConnector.regelRequestsChannel;

public class RegelTestData
{
   public static final String HANDLAGGNING_INSTANCE_BASE_URL = "https://handlaggning.example.com";

   public static final String DEFAULT_AKTIVITET_ID = "9b9d8261-559b-48db-b8bb-cbf61401c0ae";

   /**
    * Creates a Regel request payload with the specified base URL, aktivitetId, and type.
    *
    * @param handlaggningId            ID of the handläggning
    * @param aktivitetId               ID of the aktivitet
    * @param type                      message type
    * @param handlaggningInstanceBaseUrl per-request base URL of the target handläggning instance
    * @return a fully populated {@link RegelRequestMessagePayload}
    */
   public static RegelRequestMessagePayload newRegelRequestMessagePayload(
         String handlaggningId, String aktivitetId, String type, String handlaggningInstanceBaseUrl)
   {
      RegelRequestMessagePayload payload = new RegelRequestMessagePayload();
      RegelRequestMessagePayloadData data = new RegelRequestMessagePayloadData();
      data.setHandlaggningId(handlaggningId);
      data.setAktivitetId(aktivitetId);
      data.setHandlaggningInstanceBaseUrl(handlaggningInstanceBaseUrl);
      payload.setSpecversion(SpecVersion.NUMBER_1_DOT_0);
      payload.setId("99994567-89ab-4cde-9012-3456789abcde");
      payload.setSource("TestSource-001");
      payload.setType(type);
      payload.setKogitoprocid("234567");
      payload.setKogitorootprocid("123456");
      payload.setKogitorootprociid("77774567-89ab-4cde-9012-3456789abcde");
      payload.setKogitoparentprociid("88884567-89ab-4cde-9012-3456789abcde");
      payload.setKogitoprocinstanceid("66664567-89ab-4cde-9012-3456789abcde");
      payload.setKogitoprocist("345678");
      payload.setKogitoprocversion("111");
      payload.setKogitoproctype(KogitoProcType.BPMN);
      payload.setKogitoprocrefid("56789");
      payload.setData(data);
      return payload;
   }

   /**
    * Creates a Regel request payload using default aktivitetId, type, and base URL.
    *
    * @param handlaggningId ID of the handläggning
    * @return a fully populated {@link RegelRequestMessagePayload}
    */
   public static RegelRequestMessagePayload newRegelRequestMessagePayload(String handlaggningId)
   {
      return newRegelRequestMessagePayload(handlaggningId, DEFAULT_AKTIVITET_ID, regelRequestsChannel,
            HANDLAGGNING_INSTANCE_BASE_URL);
   }
}
