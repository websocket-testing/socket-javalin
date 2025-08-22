package controllers

import io.javalin.Javalin
import io.javalin.http.Context

class userController{
    fun register(app: Javalin){
        app.post("/findme"){ ctx -> findUsername(ctx)};
    }

    private fun findUsername(ctx: Context){
        val req = ctx.bodyAsClass(findUserNameReq::class.java)

        if (req.name == "Khaw")
            ctx.result("User is founded")
        else ctx.result("Not found xxx")
    }
}

//data
data class findUserNameReq(val name: String)