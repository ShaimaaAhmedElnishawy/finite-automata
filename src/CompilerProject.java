/*
             *compilers theory final project*

package compiler.project;

/**
 *
 * @author shaimaa
 */
public class CompilerProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String input="aba";
        int state=1;
        
        for(char ch:input.toCharArray()){
        switch(state){
            case 1:
                if(ch=='a'){
                state=2;
                }
                else{
                    state=-1;}
                break; 
                
            case 2:
                if(ch=='a'){
                state=1;
                }
                else if(ch=='b'){
                state=3;   //state=2,3
                }
                else{
                state=-1;
                } break;
            case 3:
                if(ch=='b'){
                state=3;  //state=2,3
                }
                else if(ch=='a'){
                state=4;   //state=1,2
                }
                else{
                state=-1;
                } break;
                
            case 4:
            if(ch=='a'){
            state=4;   //state=1,2
            }
            else if(ch=='b'){
            state=3;   //state=2,3
            }
            else{
            state=-1;
            }
            
            default:
            break;
            
        }
        }
        
        if(state==3||state==4||state==2){
            System.out.println("ACCEPTED");
        }
        else{
            System.out.println("REJECTED");
        }  
        
    }
    
}
