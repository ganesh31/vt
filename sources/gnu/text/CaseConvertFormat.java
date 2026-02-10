package gnu.text;

import java.io.IOException;
import java.io.Writer;
import java.text.FieldPosition;
import java.text.Format;

/* loaded from: classes.dex */
public class CaseConvertFormat extends ReportFormat {
    Format baseFormat;
    char code;

    public CaseConvertFormat(Format format, char c) {
        this.baseFormat = format;
        this.code = c;
    }

    public Format getBaseFormat() {
        return this.baseFormat;
    }

    public void setBaseFormat(Format format) {
        this.baseFormat = format;
    }

    @Override // gnu.text.ReportFormat
    public int format(Object[] objArr, int i, Writer writer, FieldPosition fieldPosition) throws IOException {
        StringBuffer stringBuffer = new StringBuffer(100);
        int i2 = format(this.baseFormat, objArr, i, stringBuffer, fieldPosition);
        int length = stringBuffer.length();
        char lowerCase = ' ';
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = stringBuffer.charAt(i3);
            char c = this.code;
            if (c == 'U') {
                lowerCase = Character.toUpperCase(cCharAt);
            } else if ((c == 'T' && i3 == 0) || (this.code == 'C' && !Character.isLetterOrDigit(lowerCase))) {
                lowerCase = Character.toTitleCase(cCharAt);
            } else {
                lowerCase = Character.toLowerCase(cCharAt);
            }
            writer.write(lowerCase);
        }
        return i2;
    }
}
