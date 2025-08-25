package javaclass.Week6.Vehicle;

public class Vehicles {

        private String brandName;
        private int maxSpped;

        public Vehicles(String brandName, int maxSpeed){
            this.brandName=brandName;
            this.maxSpped=maxSpeed;

        }

        public String getBrandName() {
            return brandName;
        }

        public void setBrandName(String brandname) {
            this.brandName = brandname;
        }

        public int getMaxSpeed() {
            return maxSpped;
        }

        public void setMaxSpeed(int maxSpeed) {
            this.maxSpped = maxSpeed;
        }

        public void displayInfo() {
            System.out.println("brand name=" + brandName);
            System.out.println("max speed=" +maxSpped);
        }

    }
