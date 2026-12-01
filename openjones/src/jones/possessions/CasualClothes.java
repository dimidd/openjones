/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package jones.possessions;

/**
 *
 * @author dimid
 */
public class CasualClothes extends Clothes {
    public static final int  BASE_VALUE = 50;
    
    public CasualClothes () {
        super(BASE_VALUE,"Casual Clothes",1);
    }

    @Override
    public CasualClothes deepCopy() {
        CasualClothes result = new CasualClothes();
        result._unitValue = _unitValue;
        result._level = _level;

        return result;
    }

}
