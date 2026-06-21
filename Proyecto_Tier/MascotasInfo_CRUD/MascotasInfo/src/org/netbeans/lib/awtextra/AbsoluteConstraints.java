package org.netbeans.lib.awtextra;

import java.awt.Dimension;
import java.awt.Point;

public class AbsoluteConstraints implements java.io.Serializable {
    public int x;
    public int y;
    public int width;
    public int height;

    public AbsoluteConstraints(Point pos) {
        this(pos.x, pos.y, -1, -1);
    }

    public AbsoluteConstraints(Point pos, Dimension size) {
        this(pos.x, pos.y, size.width, size.height);
    }

    public AbsoluteConstraints(int x, int y) {
        this(x, y, -1, -1);
    }

    public AbsoluteConstraints(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}
