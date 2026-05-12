package handlers;

import commands.Command;
import model.Player;

public class HandlerChain {

    private final CommandHandler chainHead;

    public HandlerChain( Player player ) {

        // declare handlers
        CommandHandler move = new MoveHandler( player );
        CommandHandler take = new TakeHandler( player );
        CommandHandler inv = new InventoryHandler( player );
        CommandHandler look = new LookHandler( player );
        CommandHandler save = new SaveHandler(player);
        CommandHandler fight = new FightHandler(player);
        CommandHandler use = new UseHandler(player);
        CommandHandler buy = new BuyHandler(player);
        CommandHandler equip = new EquipHandler(player);
        CommandHandler remove = new RemoveHandler(player);
        CommandHandler stats = new StatsHandler(player);
        CommandHandler achieve = new AchievementHandler(player);
        CommandHandler read = new ReadHandler(player);
        CommandHandler unknown = new UnknownHandler(player);

        // link handlers in chain
        move.setNext( take );
        take.setNext( inv );
        inv.setNext( look );
        look.setNext( save );
        save.setNext( fight );
        fight.setNext( use );
        use.setNext( equip );
        equip.setNext( remove );
        remove.setNext( buy );
        buy.setNext( stats );
        stats.setNext( achieve );
        achieve.setNext( read );
        read.setNext( unknown );


        // set chain start
        this.chainHead = move;

    }

    // send input to first handler in chain
    public Command parse( String input ) {
        return chainHead.tryParse( input );
    }


}
