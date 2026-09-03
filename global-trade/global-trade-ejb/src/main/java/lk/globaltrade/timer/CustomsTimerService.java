package lk.globaltrade.timer;

import jakarta.ejb.EJB;
import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import lk.globaltrade.service.CustomsService;
import lk.globaltrade.servicebeans.CustomsServiceBean;

@Singleton
public class CustomsTimerService {

    @EJB
    private CustomsService  customsService;

    @Schedule(
            hour = "8",
            minute = "0",
            second = "0",
            persistent = false
    )
    public void checkCustomsDeadlines() {

        System.out.println("Customs Timer Started...");

        // Check pending customs records
        customsService.checkCustomsDeadlines();

        System.out.println("Customs Timer Completed...");
    }

}
