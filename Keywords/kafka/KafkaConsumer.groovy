package kafka

import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer
import com.kms.katalon.core.util.KeywordUtil
import java.time.Duration
import java.util.Properties
import java.util.Arrays

class KafkaConsumerKeyword {

    static KafkaConsumer<String, String> consumer

    static void connect(String bootstrap, String topic, String groupId) {

        Properties props = new Properties()
        props.put("bootstrap.servers", bootstrap)
        props.put("key.deserializer", StringDeserializer.class.getName())
        props.put("value.deserializer", StringDeserializer.class.getName())
        props.put("group.id", groupId)
        props.put("auto.offset.reset", "earliest")
        props.put("enable.auto.commit", "true")

        consumer = new KafkaConsumer<>(props)
        consumer.subscribe(Arrays.asList(topic))

        KeywordUtil.logInfo("Kafka connected & subscribed to topic: " + topic)
    }

    static String pollMessage(int timeoutMillis) {
        def records = consumer.poll(Duration.ofMillis(timeoutMillis))
        for (record in records) {
            KeywordUtil.logInfo("Kafka Message: " + record.value())
            return record.value()
        }
        return null
    }
}
