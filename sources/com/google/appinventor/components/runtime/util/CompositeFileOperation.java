package com.google.appinventor.components.runtime.util;

import com.google.appinventor.components.common.FileScope;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.Form;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class CompositeFileOperation extends FileOperation implements Iterable<FileOperand> {
    private final List<FileOperand> a;

    /* renamed from: a, reason: collision with other field name */
    private final Set<String> f1844a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1845a;

    @Override // com.google.appinventor.components.runtime.util.FileOperation
    protected abstract void performOperation();

    public static class FileOperand {
        private final FileAccessMode a;

        /* renamed from: a, reason: collision with other field name */
        private final String f1846a;

        FileOperand(String str, FileAccessMode fileAccessMode) {
            this.f1846a = str;
            this.a = fileAccessMode;
        }

        public String getFile() {
            return this.f1846a;
        }

        public FileAccessMode getMode() {
            return this.a;
        }
    }

    public CompositeFileOperation(Form form, Component component, String str, boolean z) {
        super(form, component, str, z);
        this.a = new ArrayList();
        this.f1844a = new HashSet();
        this.f1845a = false;
    }

    public void addFile(FileScope fileScope, String str, FileAccessMode fileAccessMode) {
        FileOperand fileOperand = new FileOperand(FileUtil.resolveFileName(this.form, str, fileScope), fileAccessMode);
        this.a.add(fileOperand);
        this.f1844a.add(FileUtil.getNeededPermission(this.form, str, fileAccessMode));
        this.f1845a |= FileUtil.isExternalStorageUri(this.form, fileOperand.f1846a);
    }

    @Override // com.google.appinventor.components.runtime.util.FileOperation
    public List<String> getPermissions() {
        return new ArrayList(this.f1844a);
    }

    @Override // com.google.appinventor.components.runtime.util.FileOperation
    protected boolean needsExternalStorage() {
        return this.f1845a;
    }

    @Override // java.lang.Iterable
    public Iterator<FileOperand> iterator() {
        return this.a.iterator();
    }
}
