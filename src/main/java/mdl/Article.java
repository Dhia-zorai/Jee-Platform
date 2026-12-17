package mdl;

import java.io.Serializable;

public class Article implements Serializable{
    private String desc;
    private double prix;

    public void Article(){
        this.desc="RAS";
        this.prix=0.0;
    };

    public Article(String desc,double prix){
        this.desc=desc;
        this.prix=prix;
    }

    public String getDesc(){
        return this.desc;
    }
    public void setDesc(String desc){
        this.desc=desc;
    }
    public double getPrix(){
        return this.prix;   }
    public void setPrix(double prix){
        this.prix=prix;
    }

    @Override
    public boolean equals(Object obj){
        if(obj instanceof Article){
            Article a=(Article)obj;
            return this.desc.equals(a.desc) && this.prix==a.prix;
        }
        return false;
    }

}
