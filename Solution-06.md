```java
import java.util.*;

class HW06 {

    ...

        void interpret(Token token) {
            if (token.type == Token.TYPE_STRING) {
                String string = token.getString();
                if (string.equals("pstack")) {
                    stackPrint();
                } else if (string.equals("dup")) {
                    Token any = stackPopToken();
                    stackPush(any);
                    stackPush(any);
                } else if (string.equals("exch")) {
                    Token token2 = stackPopToken();
                    Token token1 = stackPopToken();
                    stackPush(token2);
                    stackPush(token1);
                } else if (string.equals("def")) {
                    Token value = stackPopToken();
                    String key = stackPopString();
                    mapPut(key, value);
                } else if (string.equals("sqrt")) {
                    stackPush(Math.sqrt(stackPopDouble()));
                } else {
                    if (string.charAt(0) == '/') {
                        stackPush(string.substring(1, string.length()));
                    } else if (mapContainsKey(string)) {
                        Token any = mapGet(string);
                        if (any.type == Token.TYPE_LIST) {
                            interpret(any.getList());
                        } else {
                            interpret(any);
                        }
                    } else {
                        double num2 = stackPopDouble();
                        double num1 = stackPopDouble();
                        if      (string.equals("add")) { stackPush(num1 +  num2); }
                        else if (string.equals("sub")) { stackPush(num1 -  num2); }
                        else if (string.equals("eq" )) { stackPush(num1 == num2); }
                        else if (string.equals("neq")) { stackPush(num1 != num2); }
                        else if (string.equals("mul")) { stackPush(num1 *  num2); }
                    }
                }
            } else {
                stackPush(token);
            }
        }
    }

    ...

}
```