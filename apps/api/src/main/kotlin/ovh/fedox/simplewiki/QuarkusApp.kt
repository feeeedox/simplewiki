package ovh.fedox.simplewiki

import io.quarkus.runtime.Quarkus
import io.quarkus.runtime.QuarkusApplication
import io.quarkus.runtime.annotations.QuarkusMain
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition
import org.eclipse.microprofile.openapi.annotations.info.Contact
import org.eclipse.microprofile.openapi.annotations.info.Info

@OpenAPIDefinition(
  info = Info(
    title = "SimpleWiki - API",
    version = "1.0",
    description = "API for SimpleWiki",
    contact = Contact(name = "Fedox", email = "f3dox@proton.me", url = "https://fedox.ovh")
  )
)
@QuarkusMain
class QuarkusApp : QuarkusApplication {

  override fun run(vararg args: String?): Int {
    Quarkus.waitForExit()
    return 0
  }

}
