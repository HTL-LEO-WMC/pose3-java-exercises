package at.htlleonding.patterns.mvvm;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.drinks.Espresso;
import at.htlleonding.patterns.drinks.Tea;
import at.htlleonding.patterns.mvc.Order;

import java.beans.PropertyChangeListener;
import java.util.Locale;
import java.beans.PropertyChangeSupport;

// ViewModel: observable properties the view binds to, commands the view invokes, no view code
public class OrderViewModel {

    private final Order mModel;
    private final PropertyChangeSupport mChanges = new PropertyChangeSupport(this);

    private int mItemCount;
    private String mTotalText = "0.00 EUR";
    private boolean mCheckoutEnabled;
    private String mMessage = "";

    public OrderViewModel(Order model) {
        mModel = model;
        mModel.addListener(this::refresh);          // model changed: recompute the properties
    }

    // ---- binding: the view subscribes here
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        mChanges.addPropertyChangeListener(listener);
    }

    public int getItemCount() { return mItemCount; }
    public String getTotalText() { return mTotalText; }
    public boolean isCheckoutEnabled() { return mCheckoutEnabled; }
    public String getMessage() { return mMessage; }

    // ---- commands: the view calls these, nothing else
    public void addDrink(String name) {
        Drink drink = switch (name.toLowerCase()) {
            case "espresso" -> new Espresso();
            case "tea" -> new Tea();
            default -> null;
        };
        if (drink == null) {
            setMessage("we do not serve " + name);
            return;
        }
        mModel.add(drink);
        setMessage("");
    }

    public void checkout() {
        if (!mCheckoutEnabled) {
            setMessage("nothing to pay");
            return;
        }
        mModel.checkout();
        setMessage("thank you");
    }

    // ---- presentation logic: model state becomes view-ready properties
    private void refresh() {
        int oldCount = mItemCount;
        String oldTotal = mTotalText;
        boolean oldEnabled = mCheckoutEnabled;

        mItemCount = mModel.getItems().size();
        mTotalText = String.format(Locale.ROOT, "%.2f EUR", mModel.getTotal());
        mCheckoutEnabled = mItemCount > 0 && !mModel.isPaid();

        mChanges.firePropertyChange("itemCount", oldCount, mItemCount);
        mChanges.firePropertyChange("totalText", oldTotal, mTotalText);
        mChanges.firePropertyChange("checkoutEnabled", oldEnabled, mCheckoutEnabled);
    }

    private void setMessage(String message) {
        String old = mMessage;
        mMessage = message;
        mChanges.firePropertyChange("message", old, message);
    }
}
