package lk.globaltrade.timer;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import lk.globaltrade.dto.SupplierPerformanceDTO;
import lk.globaltrade.dto.VendorPerformanceEmailDTO;
import lk.globaltrade.entity.SupplierPerformance;
import lk.globaltrade.service.SupplierPerformanceService;
import lk.globaltrade.servicebeans.VendorPerformanceEmailProducer;

@Singleton
public class VendorPerformanceTimer {

    @EJB
    private SupplierPerformanceService supplierPerformanceService;

    @EJB
    private VendorPerformanceEmailProducer emailProducer;

    @PostConstruct
    public void init() {

        System.out.println(
                "Vendor Performance Timer initialized."
        );
    }


    @Schedule(
            dayOfMonth = "1",
            month = "*",
            hour = "0",
            minute = "0",
            second = "0",
            persistent = true
    )
    public void monthlyVendorPerformanceAssessment() {

        System.out.println(
                "Monthly Vendor Performance Assessment Started"
        );


        Double averageScore =
                supplierPerformanceService
                        .calculateAverageScore();


        System.out.println(
                "Average Supplier Performance Score: "
                        + averageScore
        );

        //  Find top performer
        SupplierPerformanceDTO topPerformer =
                supplierPerformanceService
                        .getTopPerformer();


        if (topPerformer != null) {

            System.out.println(
                    "Top Performer: "
                            + topPerformer.getCompanyName()
            );

            System.out.println(
                    "Top Performer Score: "
                            + topPerformer.getOverallScore()
            );

            VendorPerformanceEmailDTO emailDTO =
                    new VendorPerformanceEmailDTO();

            String adminEmail = supplierPerformanceService.getAdminEmail();

            if (adminEmail != null) {

                emailDTO.setEmail(
                        adminEmail
                );

                emailDTO.setSupplierName(
                        "GlobalTrade"
                );

                emailDTO.setAverageScore(
                        averageScore
                );

                emailDTO.setTopPerformer(
                        topPerformer.getCompanyName()
                );

                emailDTO.setTopPerformerScore(
                        topPerformer.getOverallScore()
                );



                //Send report through JMS

                emailProducer.sendPerformanceReport(
                        emailDTO
                );

            } else {

                System.out.println(
                        "No active ADMIN email found."
                );
            }

        } else {

            System.out.println(
                    "No supplier performance data found."
            );

        }

        System.out.println(
                "Monthly Vendor Performance Assessment Completed"
        );
    }

}
