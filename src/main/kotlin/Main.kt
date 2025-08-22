
import com.fasterxml.jackson.databind.SerializationFeature
import controllers.userController
import io.javalin.Javalin
import io.javalin.json.JavalinJackson
import io.javalin.websocket.WsContext


fun main() {
    val app = Javalin.create {
        it.jsonMapper(JavalinJackson().updateMapper { mapper ->
            mapper.enable(SerializationFeature.INDENT_OUTPUT)
        })
    }
        .get("/") { ctx -> ctx.result("Hello World") }
        .start(7070)

    userController().register(app)

    val clients = mutableSetOf<WsContext>()
    // WebSocket endpoint
    app.ws("/chat/{groupId}/{name}") { ws ->
        ws.onConnect { clients.add(it) }

        ws.onMessage { ctx ->
            val senderGroup = ctx.pathParam("groupId")
            val name = ctx.pathParam("name")
            clients.forEach {
                val groupId = it.pathParam("groupId")

                if(senderGroup == groupId){
                    if (it.session.isOpen) it.send(name + ": "+ ctx.message())
                }
            }
        }
        ws.onClose { clients.remove(it) }
    }
}

