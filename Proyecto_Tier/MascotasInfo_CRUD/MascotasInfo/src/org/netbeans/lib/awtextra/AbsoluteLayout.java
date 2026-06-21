package org.netbeans.lib.awtextra;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.LayoutManager2;
import java.util.HashMap;
import java.util.Map;

public class AbsoluteLayout implements LayoutManager2, java.io.Serializable {
    private final Map<Component, AbsoluteConstraints> constraints = new HashMap<Component, AbsoluteConstraints>();

    @Override
    public void addLayoutComponent(Component comp, Object cons) {
        if (cons instanceof AbsoluteConstraints) {
            constraints.put(comp, (AbsoluteConstraints) cons);
        } else {
            constraints.put(comp, new AbsoluteConstraints(0, 0, -1, -1));
        }
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {
        constraints.put(comp, new AbsoluteConstraints(0, 0, -1, -1));
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        constraints.remove(comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        int maxX = 0;
        int maxY = 0;
        for (Component comp : parent.getComponents()) {
            AbsoluteConstraints ac = constraints.get(comp);
            if (ac == null) continue;
            Dimension size = comp.getPreferredSize();
            int w = ac.width >= 0 ? ac.width : size.width;
            int h = ac.height >= 0 ? ac.height : size.height;
            maxX = Math.max(maxX, ac.x + w);
            maxY = Math.max(maxY, ac.y + h);
        }
        java.awt.Insets in = parent.getInsets();
        return new Dimension(maxX + in.left + in.right, maxY + in.top + in.bottom);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return preferredLayoutSize(parent);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public float getLayoutAlignmentX(Container target) {
        return 0.5f;
    }

    @Override
    public float getLayoutAlignmentY(Container target) {
        return 0.5f;
    }

    @Override
    public void invalidateLayout(Container target) {
    }

    @Override
    public void layoutContainer(Container parent) {
        java.awt.Insets in = parent.getInsets();
        for (Component comp : parent.getComponents()) {
            AbsoluteConstraints ac = constraints.get(comp);
            if (ac == null) continue;
            Dimension size = comp.getPreferredSize();
            int w = ac.width >= 0 ? ac.width : size.width;
            int h = ac.height >= 0 ? ac.height : size.height;
            comp.setBounds(in.left + ac.x, in.top + ac.y, w, h);
        }
    }
}
