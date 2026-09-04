import lk.globaltrade.service.CustomsService;
import lk.globaltrade.timer.CustomsTimerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class CustomsTimerServiceTest {

    @Mock
    private CustomsService customsService;

    @InjectMocks
    private CustomsTimerService customsTimerService;

    @Test
    void shouldInvokeCustomsDeadlineCheck() {

        customsTimerService.checkCustomsDeadlines();

        verify(customsService, times(1))
                .checkCustomsDeadlines();
    }

}
