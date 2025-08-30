package guru.springframework.spring6di.services.faux;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile({"dev","default"})
@Service("faux")
public class DevFaux implements FauxService {
    @Override
    public String getString() {
        return "Dev Faux";
    }
}
