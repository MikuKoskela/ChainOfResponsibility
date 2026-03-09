public class FeedBackHandler extends Handler {


    @Override
    public String process(Message message) {

        if(!(message.type == Type.FEEDBACK)){ return "."; }
        return "Thank you for your feedback!";

    }
}

