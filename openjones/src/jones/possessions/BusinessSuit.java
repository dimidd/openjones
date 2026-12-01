/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package jones.possessions;

/**
 *
 * @author dimid <dimidd@gmail.com>
 */
public class BusinessSuit extends Clothes {
        
    public static final int  BASE_VALUE = 150;

    public  BusinessSuit () {
        super(BASE_VALUE,"Business Suit",3);
    }

    @Override
    public BusinessSuit deepCopy() {
        BusinessSuit result = new BusinessSuit();
        result._unitValue = _unitValue;
        result._level = _level;

        return result;
    }

}
