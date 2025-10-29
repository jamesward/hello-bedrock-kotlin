import aws.sdk.kotlin.services.bedrockruntime.BedrockRuntimeClient
import aws.sdk.kotlin.services.bedrockruntime.converse
import aws.sdk.kotlin.services.bedrockruntime.model.ContentBlock
import aws.sdk.kotlin.services.bedrockruntime.model.ConversationRole
import aws.sdk.kotlin.services.bedrockruntime.model.ConverseResponse
import aws.sdk.kotlin.services.bedrockruntime.model.Message

suspend fun askBedrock(s: String): ConverseResponse =
    // fromEnvironment enables use of AWS_BEARER_TOKEN_BEDROCK
    BedrockRuntimeClient.fromEnvironment {
        region = "us-west-2"
    }.use {
        it.converse {
            modelId = "us.amazon.nova-lite-v1:0"
            messages = listOf(
                Message {
                    role = ConversationRole.User
                    content = listOf(
                        ContentBlock.Text(s)
                    )
                }
            )
        }
    }


suspend fun main() {
    val q = "What is great about Kotlin 2.0?"
    val a = askBedrock(q).output?.asMessageOrNull()?.content?.firstOrNull()?.asTextOrNull()
    println(a)
}
