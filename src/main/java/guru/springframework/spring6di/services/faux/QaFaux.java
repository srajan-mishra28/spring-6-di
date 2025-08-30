package guru.springframework.spring6di.services.faux;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("qa")
@Service("faux")
public class QaFaux implements FauxService {
    @Override
    public String getString() {
        return "QA Faux";
    }
}
