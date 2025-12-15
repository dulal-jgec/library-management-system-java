package Library.model;

public class Member {
    private int memberId;
    private  String name ;
    private String ph_no;
    private Integer issuedBookId;

    public Member(int memberId, String name , String ph_no){
        this.memberId=memberId;
        this.name = name ;
        this.ph_no=ph_no;
        this.issuedBookId= null;
    }

    public int getMemberId(){
        return memberId;
    }
    public String getName(){
        return name;
    }

    public String getPh_no(){
        return ph_no;

    }

    public Integer getIssuedBookId() {
        return issuedBookId;
    }

    public void setIssuedBookId(Integer issuedBookId){
        this.issuedBookId = issuedBookId;
    }

    public boolean hasIssuedBook(){
        return issuedBookId!=null;
    }
}
