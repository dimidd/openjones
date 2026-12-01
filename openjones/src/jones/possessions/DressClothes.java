/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package jones.possessions;

/**
 *
 * @author dimid <dimidd@gmail.com>
 */
public class DressClothes extends Clothes {
    public static final int  BASE_VALUE = 75;
    
    public DressClothes () {
        super(BASE_VALUE,"Dress Clothes",2);
    }

    @Override
    public DressClothes deepCopy() {
        DressClothes result = new DressClothes();
        result._unitValue = _unitValue;
        result._level = _level;

        return result;
    }
}
