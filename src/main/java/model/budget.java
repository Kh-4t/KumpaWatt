package model;

public class budget {

        private int id;
        private int menageId;
        private String periode;       // ex. "2026-11"
        private double budgetFcfa;
        private double seuilAlertePct;
        private double tarifKwh;

        public budget() {}

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public int getMenageId() { return menageId; }
        public void setMenageId(int menageId) { this.menageId = menageId; }
        public String getPeriode() { return periode; }
        public void setPeriode(String periode) { this.periode = periode; }
        public double getBudgetFcfa() { return budgetFcfa; }
        public void setBudgetFcfa(double budgetFcfa) { this.budgetFcfa = budgetFcfa; }
        public double getSeuilAlertePct() { return seuilAlertePct; }
        public void setSeuilAlertePct(double seuilAlertePct) { this.seuilAlertePct = seuilAlertePct; }
        public double getTarifKwh() { return tarifKwh; }
        public void setTarifKwh(double tarifKwh) { this.tarifKwh = tarifKwh; }
    }

