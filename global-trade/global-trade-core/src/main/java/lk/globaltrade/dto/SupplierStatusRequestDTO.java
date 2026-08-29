package lk.globaltrade.dto;

import lk.globaltrade.enums.SupplierStatus;

public class SupplierStatusRequestDTO{

        private SupplierStatus status;

        public SupplierStatus getStatus() {
            return status;
        }
        public void setStatus(SupplierStatus status) {
            this.status = status;
        }
}
