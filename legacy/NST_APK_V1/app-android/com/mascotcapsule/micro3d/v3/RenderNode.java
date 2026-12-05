package com.mascotcapsule.micro3d.v3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Stack;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
abstract class RenderNode implements Runnable {

    public static final class FigureNode extends RenderNode {
        private final Model data;
        private Effect3D effect;
        private final Figure figure;
        private FigureLayout layout;
        private final FloatBuffer normals;
        private Render render;
        private final Stack<FigureNode> stack;
        Texture[] textures;
        private final FloatBuffer vertices;
        private int x;
        private int y;

        public FigureNode(Render render, Figure figure, int i, int i2, FigureLayout figureLayout, Effect3D effect3D) {
            this.stack = figure.stack;
            Model model = figure.data;
            this.data = model;
            this.figure = figure;
            this.vertices = ByteBuffer.allocateDirect(model.vertexArrayCapacity).order(ByteOrder.nativeOrder()).asFloatBuffer();
            if (model.originalNormals != null) {
                this.normals = ByteBuffer.allocateDirect(model.vertexArrayCapacity).order(ByteOrder.nativeOrder()).asFloatBuffer();
            } else {
                this.normals = null;
            }
            setData(render, i, i2, figureLayout, effect3D);
        }

        @Override // com.mascotcapsule.micro3d.v3.RenderNode
        public void recycle() {
            this.stack.push(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.render.renderFigure(this.data, this.x, this.y, this.layout, this.textures, this.effect, this.vertices, this.normals);
        }

        public void setData(Render render, int i, int i2, FigureLayout figureLayout, Effect3D effect3D) {
            this.render = render;
            FigureLayout figureLayout2 = this.layout;
            if (figureLayout2 != null) {
                figureLayout2.set(figureLayout);
            } else {
                this.layout = new FigureLayout(figureLayout);
            }
            Effect3D effect3D2 = this.effect;
            if (effect3D2 != null) {
                effect3D2.set(effect3D);
            } else {
                this.effect = new Effect3D(effect3D);
            }
            this.x = i;
            this.y = i2;
            synchronized (this.figure) {
                try {
                    FloatBuffer floatBuffer = this.vertices;
                    Model model = this.data;
                    Utils.fillBuffer(floatBuffer, model.vertices, model.indices);
                    FloatBuffer floatBuffer2 = this.normals;
                    if (floatBuffer2 != null) {
                        Model model2 = this.data;
                        Utils.fillBuffer(floatBuffer2, model2.normals, model2.indices);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void recycle() {
    }
}
