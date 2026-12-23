package AssignmentDay12.hospitalBill;


enum VisitType{
    OUTPATIENT,
    INPATIENT,
    EMERGENCY;
}
abstract class Visit{
    final int visitId;
    Patient patient;
    Doctor doctor;
    int month;

    Visit(int id,Patient p,Doctor d,int month){
        visitId=id;
        patient=p;
        doctor=d;
        this.month=month;
    }

    abstract double calculateBill();
}
class Patient{
    int id;
    String name;
    Patient(int id,String name){
        this.id=id;
        this.name=name;
    }
}

class Doctor{
    int id;
    String name;
    String department;
    Doctor(int id,String name,String department){
        this.id=id;
        this.name=name;
        this.department=department;
    }
}


class OutPatientVisit extends Visit{
    double fee;
    OutPatientVisit(int id,Patient p,Doctor d,int month,double fee){
        super(id,p,d,month);
        this.fee=fee;
    }
    double calculateBill(){
        return fee;
    }
}

class InPatientVisit extends Visit{
    double charge;
    int days;

    InPatientVisit(int id,Patient p,Doctor d,int month,double charge,int days){
        super(id,p,d,month);
        this.charge=charge;
        this.days=days;
    }
    double calculateBill(){
        return charge*days;
    }
}

class EmergencyVisit extends Visit{
    double fee;
    double surcharge;

    EmergencyVisit(int id,Patient p,Doctor d,int month,double fee,double surcharge){
        super(id,p,d,month);
        this.fee=fee;
        this.surcharge=surcharge;
    }

    double calculateBill(){
        return fee+surcharge;
    }
}

public class HospitalBillingSystem{
    public static void main(String[] args){

        Patient p1=new Patient(1,"A");
        Patient p2=new Patient(2,"P");
        Doctor d1=new Doctor(1,"R","Cardiology");
        Doctor d2=new Doctor(2,"M","Neurology");

        Visit[] visits={new OutPatientVisit(101,p1,d1,1,500),
                new InPatientVisit(102,p2,d2,1,2000,3),
                new EmergencyVisit(103,p1,d1,2,3000,1000)
        };

        for(Visit v:visits){
            System.out.println(v.visitId+" "+v.patient.name+" "+v.doctor.name);
        }

        double[][] totals=new double[2][12];
        for(Visit v:visits){
            int dept=v.doctor.department.equals("Cardiology")?0:1;
            totals[dept][v.month-1]+=v.calculateBill();
        }

        for(int i=0;i<2;i++){
            for(int j=0;j<12;j++){
                if(totals[i][j]>0)
                    System.out.println("Department "+i+" Month "+(j+1)+" Total "+totals[i][j]);
            }
        }
    }
}
