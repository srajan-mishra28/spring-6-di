package guru.springframework.spring6di.controllers;

import guru.springframework.spring6di.services.faux.FauxService;
import org.springframework.stereotype.Controller;


@Controller
public record FauxController(FauxService fauxService) {

    public String getString() {
        return fauxService.getString();
    }

}
