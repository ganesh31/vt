package kawa;

import gnu.kawa.models.Paintable;
import gnu.kawa.models.Viewable;
import gnu.kawa.swingviews.SwingDisplay;
import java.awt.Component;
import javax.swing.JPanel;
import javax.swing.text.AttributeSet;
import javax.swing.text.ComponentView;
import javax.swing.text.Element;
import javax.swing.text.StyledEditorKit;
import javax.swing.text.View;
import javax.swing.text.ViewFactory;

/* compiled from: ReplPane.java */
/* loaded from: classes.dex */
class ReplEditorKit extends StyledEditorKit {
    ViewFactory factory;
    final ReplPane pane;
    ViewFactory styledFactory = super.getViewFactory();

    public ReplEditorKit(final ReplPane replPane) {
        this.pane = replPane;
        this.factory = new ViewFactory() { // from class: kawa.ReplEditorKit.1
            public View create(Element element) {
                String name = element.getName();
                if (name == ReplPane.ViewableElementName) {
                    return new ComponentView(element) { // from class: kawa.ReplEditorKit.1.1
                        protected Component createComponent() {
                            AttributeSet attributes = getElement().getAttributes();
                            JPanel jPanel = new JPanel();
                            ((Viewable) attributes.getAttribute(ReplPane.ViewableAttribute)).makeView(SwingDisplay.getInstance(), jPanel);
                            if (jPanel.getComponentCount() == 1) {
                                Component component = jPanel.getComponent(0);
                                jPanel.removeAll();
                                return component;
                            }
                            jPanel.setBackground(replPane.getBackground());
                            return jPanel;
                        }
                    };
                }
                if (name == ReplPane.PaintableElementName) {
                    return new PaintableView(element, (Paintable) element.getAttributes().getAttribute(ReplPane.PaintableAttribute));
                }
                return ReplEditorKit.this.styledFactory.create(element);
            }
        };
    }

    public ViewFactory getViewFactory() {
        return this.factory;
    }
}
