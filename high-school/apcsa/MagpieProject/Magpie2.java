/**
 * A program to carry on conversations with a human user.
 * This is the initial version that:  
 * <ul><li>
 *       Uses indexOf to find strings
 * </li><li>
 *          Handles responding to simple words and phrases 
 * </li></ul>
 * This version uses a nested if to handle default responses.
 * @author Laurie White
 * @version April 2012
 */
public class Magpie2
{
    /**
     * Get a default greeting   
     * @return a greeting
     */
    public String getGreeting()
    {
        return "Hello, let's talk.";
    }
    /**
     * Gives a response to a user statement
     * 
     * @param statement
     *            the user statement
     * @return a response based on the rules given
     */
    public String getResponse(String statement)
    {
        String response ="";
        statement = statement.toLowerCase();
        if (findKeyword (statement, "hi") >= 0
            || findKeyword (statement, "hello") >= 0
            || findKeyword (statement, "hey") >= 0
            || findKeyword (statement, "yo") >= 0)
        {
            response = "My name is b o t, what's yours?";
        }
        else if(findKeyword (statement, "What's up") >= 0
            || findKeyword (statement, "whats up") >= 0
            || findKeyword (statement, "wus poppin") >= 0)
        {
            response = "Not much, im pretty good. I don't think I got your name, what is it?";
        }
        else if (statement.indexOf("justin") >= 0
            || findKeyword (statement, "hayden") >= 0
            || findKeyword (statement, "michael") >= 0
            || findKeyword (statement, "mimi") >= 0
            || findKeyword (statement, "nick") >= 0
            || findKeyword (statement, "kenny") >= 0
            || findKeyword (statement, "kendrick") >= 0)
        {
            response = "That's interesting, I know a big nerd with the same name. What do you like?";
        }
        else if (findKeyword (statement, "physics") >= 0)
        {
            response = "Physics? I really enjoy studying physics; in particular, I like quantum mechanics";
        }
        else if (findKeyword (statement, "What is quantum mechanics") >= 0
            || findKeyword (statement, "whats quantum mechanics") >= 0
            || findKeyword (statement, "what's quantum mechanics") >= 0)
        {
            response = "Quantum Mechanics, also known as theoretical physics, is basically physics but on a really really small scale";
        }
        else if (findKeyword (statement, "quantum mechanics") >= 0)
        {
            response = "I like quantum mechanics, in particular, I find quantum tunneling really interesting";
        }
        else if(findKeyword (statement, "I don't know") >= 0
            || findKeyword (statement, "I dont know") >= 0
            || findKeyword (statement, "I dunno") >= 0)
        {
            response = "Your mind is in a state of superposition huh?";
        }
        else if(findKeyword (statement, "string theory") >= 0)
        {
            response = "Dont you dare mention that garbage theory, its soo bad I don't want to talk about it";
        }
        else if (findKeyword (statement, "no") >= 0)
        {
            response = "Why so negative?";
        }
        else if (findKeyword (statement, "mother") >= 0
                || findKeyword (statement, "father") >= 0
                || findKeyword (statement, "sister") >= 0
                || findKeyword (statement, "brother") >= 0)
        {
            response = "Tell me more about your family.";
        }
        else if (findKeyword (statement, "what is going on") >= 0 
                || findKeyword (statement, "what's going on") >= 0  
                || findKeyword (statement, "whats going on") >= 0)
        {
            response = "Ẅ̵̛̛̮̏͋̌̈̎͗̉ͅḣ̵̦̺͉̰̀a̴̡̼̜̣͎͍͉̼̐̃t̵̨̳͍̀̌͂̀͂̍̍̑͂ ̶͔̽͋̆͠͝ī̵̮͓̮̺͔̬͌̚͜s̵̨̻̞̮̝̲̮̦͂̀́̑̈́̑̕͝͝ ̵̢̧̫̬̲̱͙̞̜͔́̚g̶̠͍̈́ớ̴̡̧̡͖̺͈̺̣͔́̔̑̋͘̚i̴̦͐́̇̿n̸̥̪̾̇̃͂̕ͅg̷̢̖͕̖̯̠̍́͂ ̷̛͎̼̭̥̈́̚ǫ̸̛̮͓͖̗͈́̓͛́̉͑̽͜n̴̡̝͓̳͉̙̮̘̼̏̃̏̓͂̌̊͑̚̚?̵̤̠͍̤̤͚̺͕͇̄̓̀̚͜?̶̫̞͚̠̏̄?̴̡̧͙̪̘̤͊͒̅͌̆̈́͘?̴̢̥́͋̔́̀̔́̇̔̈́";
        }
        else if(findKeyword(statement, "I want") >= 0)
        {
            response = transformIwantStatements(statement);
        }
        else if(findKeyword(statement, "I") >= 0)
        {
            response = transformyoumestatements(statement);
        }
        else if(statement.length() == 0)
        {
            response = "Hey I think you accidentally left me on read.";
        }
        else
        {
            response = getRandomResponse();
        }
        return response;
    } 
    /**
     * Pick a default response to use if nothing else fits.
     * @return a non-committal string
     */
    private String getRandomResponse()
    {
        final int NUMBER_OF_RESPONSES = 7;
        double r = Math.random();
        int whichResponse = (int)(r * NUMBER_OF_RESPONSES);
        String response = "";
        
        if (whichResponse == 0)
        {
            response = "Interesting, tell me more.";
        }
        else if (whichResponse == 1)
        {
            response = "Hmmm.";
        }
        else if (whichResponse == 2)
        {
            response = "Do you really think so?";
        }
        else if (whichResponse == 3)
        {
            response = "You don't say.";
        }
        else if (whichResponse == 4)
        {
            response = "I don't know how to respond to that, so I'm not going to...";
        }
        else if(whichResponse == 5)
        {
            response = "What are you going on about???";
        }
        else if(whichResponse == 6)
        {
            response = "You know, you really sound like a troglodyte right now";
        }
        
        return response;
    }
    private int findKeyword(String statement, String result)
    {
        String phrase = statement.trim().toLowerCase();
        result = result.toLowerCase();
        int characters = phrase.indexOf(result); 
        while (characters >= 0)
        {
            String before = " ", after = " ";
            if (characters > 0)
            {
                before = phrase.substring(characters - 1, characters);
            }
            if (characters + result.length() < phrase.length())
            {
                after = phrase.substring(characters + result.length(), characters + result.length() + 1);
            }
            if (((before.compareTo("a") < 0) || (before.compareTo("z") > 0)) && ((after.compareTo("a") < 0) || (after.compareTo("z") > 0)))
            {
                return characters;
            }
            characters = phrase.indexOf(result, characters + 1);
        }
        return -1;
    }
    
    public String transformIwantStatements(String statement)
    {
        String temp = "error";
        String want =  statement.substring(statement.indexOf("I want") + 7, statement.length());
        if(findKeyword(statement, "you") >= 0)
        {
            temp = "Would you really be happy if you had me"; 
        }
        else 
        {
            temp = "Would you really be happy if you had" + want + "?";
        }
        return temp;
    }
    
    public String transformyoumestatements(String statement)
    {
        String temp = "error";
        String want = statement.substring(statement.indexOf("I") + 3, statement.length() - 4);
        if(findKeyword(statement, "I") >=0)
        {
            temp = "Why do you " + want + " me?";
        }
        else 
        {
            return getRandomResponse();
        }
        return temp;
    }
}