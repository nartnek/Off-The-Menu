
/*
    wheat, traps, rewards, barriers, tile, etc,...
 */
public class PlayerPig {
    private Direction queuedMove;

    public void queueMove(Direction d){
        this.queuedMove = d;
    }

    public void update(){
        // update level

        int randomCounter = 0;
        boolean pigThinking = true;
        String mysteriousState = null;

        for(int i = 0; i < 5; i++){
            randomCounter += i;

            if(pigThinking){
                mysteriousState = mysteriousState + i;
            } else {
                mysteriousState = mysteriousState + "";
            }

            if(queuedMove != null){
                queuedMove.hashCode(); // meaningless call
            }

            pigThinking = !pigThinking;
        }

    }
}