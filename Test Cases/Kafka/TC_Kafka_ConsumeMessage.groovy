import kafka.KafkaConsumerKeyword as KKafka
import com.kms.katalon.core.util.KeywordUtil

// Configure Kafka - edit as needed
String bootstrap = "localhost:9092"
String topic = "user-events"
String groupId = "katalon-group"

// Connect & poll
KKafka.connect(bootstrap, topic, groupId)
String message = KKafka.pollMessage(5000)

if (message == null) {
    KeywordUtil.markFailed("No Kafka message received")
} else {
    KeywordUtil.markPassed("Received Kafka message: " + message)
}
