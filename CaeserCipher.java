public class CaeserCipher {

    public String Encrypt(String input){
        char character;
        String encrypt = "";

        for(int i=0; i<input.length(); i++){
            character = input.charAt(i);
            
            if((int)character >= 65  && (int)character <= 90){
                encrypt += (char)(65 + ((int)character-65 +3) % 26); 
            }
            else if((int)character >= 97  && (int)character <= 122){
                encrypt += (char)(97 + ((int)character-97 +3) % 26);
            }
            else encrypt += character;
        }
        return encrypt;
    }

    public String Decrypt(String input){
        char character;
        String decrypt = "";

        for(int i=0; i<input.length(); i++){
            character = input.charAt(i);
            
            if((int)character >= 65  && (int)character <= 90){
                decrypt += (char)(65 + ((int)character-65 - 3 + 26) % 26); 
            }
            else if((int)character >= 97  && (int)character <= 122){
                decrypt += (char)(97 + ((int)character-97 -3 + 26) % 26);
            }
            else decrypt += character;
        }
        return decrypt;
    }
}

