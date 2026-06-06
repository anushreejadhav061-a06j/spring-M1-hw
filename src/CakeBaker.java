public class CakeBaker {
    final Frosting frosting;
    final Syrup syrup;

    public CakeBaker(Frosting frosting,Syrup syrup){
        this.frosting=frosting;
        this.syrup=syrup;
    }

    public void bakeCake(){
        String f=frosting.getFrostingType();
        String s=syrup.getSyrupType();
        System.out.println("cake baked using " + f+" and "+ s);
        }
    }

