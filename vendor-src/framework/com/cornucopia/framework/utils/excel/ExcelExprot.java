/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.ServletOutputStream
 *  javax.servlet.http.HttpServletResponse
 *  org.apache.poi.hssf.usermodel.DVConstraint
 *  org.apache.poi.hssf.usermodel.HSSFDataValidation
 *  org.apache.poi.hssf.usermodel.HSSFWorkbook
 *  org.apache.poi.ss.usermodel.BorderStyle
 *  org.apache.poi.ss.usermodel.Cell
 *  org.apache.poi.ss.usermodel.CellStyle
 *  org.apache.poi.ss.usermodel.CellType
 *  org.apache.poi.ss.usermodel.CreationHelper
 *  org.apache.poi.ss.usermodel.DataValidation
 *  org.apache.poi.ss.usermodel.DataValidationConstraint
 *  org.apache.poi.ss.usermodel.FillPatternType
 *  org.apache.poi.ss.usermodel.Font
 *  org.apache.poi.ss.usermodel.HorizontalAlignment
 *  org.apache.poi.ss.usermodel.IndexedColors
 *  org.apache.poi.ss.usermodel.Row
 *  org.apache.poi.ss.usermodel.Sheet
 *  org.apache.poi.ss.usermodel.VerticalAlignment
 *  org.apache.poi.ss.usermodel.Workbook
 *  org.apache.poi.ss.util.CellRangeAddress
 *  org.apache.poi.ss.util.CellRangeAddressList
 *  org.apache.poi.xssf.streaming.SXSSFSheet
 *  org.apache.poi.xssf.streaming.SXSSFWorkbook
 *  org.apache.poi.xssf.usermodel.XSSFCellStyle
 *  org.apache.poi.xssf.usermodel.XSSFDataFormat
 *  org.apache.poi.xssf.usermodel.XSSFDataValidationHelper
 *  org.apache.poi.xssf.usermodel.XSSFSheet
 *  org.apache.poi.xssf.usermodel.XSSFWorkbook
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.utils.excel;

import com.cornucopia.framework.utils.excel.ExcelCallBack;
import com.cornucopia.framework.utils.excel.ExcelModel;
import com.cornucopia.framework.utils.excel.ListBoxVO;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import org.apache.poi.hssf.usermodel.DVConstraint;
import org.apache.poi.hssf.usermodel.HSSFDataValidation;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFDataValidationHelper;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExcelExprot {
    private static Logger logger = LoggerFactory.getLogger(ExcelExprot.class);
    public static final int xlsx_sheet_max_row = 100000;
    public static final int xls_sheet_max_row = 60000;
    public static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static void exportExcel(HttpServletResponse response, String fileName, ExcelModel ... excelModels) throws Exception {
        OutputStream os = null;
        Workbook wb = null;
        Sheet sheet = null;
        Row row = null;
        Object cell = null;
        CreationHelper helper = null;
        try {
            wb = ExcelExprot.createWorkbook(fileName);
            helper = wb.getCreationHelper();
            int sheetMaxRowNo = ExcelExprot.getMaxSheetMaxRowNo(wb);
            long startTime = System.currentTimeMillis();
            CellStyle titleStyle = ExcelExprot.createTitleCellStyle(wb);
            CellStyle dataStyle = ExcelExprot.createDataCellStyle(wb);
            int pageRowNo = 0;
            int columns = 0;
            for (ExcelModel excelModel : excelModels) {
                int i;
                String sheetName = excelModel.getSheetName();
                ExcelCallBack callBack = excelModel.getCallBack();
                List<?> datas = excelModel.getDatas();
                List<String> headers = excelModel.getHeaderList();
                Class<?> cls = excelModel.getDataCls();
                List<String> bodys = excelModel.getBodys();
                int n = columns = bodys == null ? 0 : bodys.size();
                if (datas != null && datas.size() + headers.size() > sheetMaxRowNo) {
                    throw new Exception(sheetName + "\u8d85\u8fc7\u4e86\u6700\u5927\u652f\u6301\u884c\u6570(" + sheetMaxRowNo + ")");
                }
                sheet = wb.createSheet(sheetName);
                sheet.setForceFormulaRecalculation(true);
                if (headers != null && headers.size() > 0) {
                    for (i = 0; i < headers.size(); ++i) {
                        String header = headers.get(i);
                        String[] titles = header.split(",");
                        row = sheet.createRow(pageRowNo++);
                        ExcelExprot.createRowData(row, helper, Arrays.asList(titles), titleStyle, callBack);
                    }
                }
                if (datas != null) {
                    for (Object obj : datas) {
                        row = sheet.createRow(pageRowNo++);
                        ExcelExprot.createRowData(row, helper, cls, obj, bodys, dataStyle, callBack, excelModel.getFormatterInfo());
                    }
                }
                try {
                    if (sheet instanceof SXSSFSheet) {
                        ((SXSSFSheet)sheet).trackAllColumnsForAutoSizing();
                    }
                    for (i = 0; i < columns; ++i) {
                        sheet.autoSizeColumn(i);
                    }
                }
                catch (Exception e1) {
                    logger.info("\u6dfb\u52a0\u81ea\u52a8\u6362\u884c\u5f02\u5e38\uff1a" + e1.getMessage(), (Throwable)e1);
                }
            }
            long finishedTime = System.currentTimeMillis();
            System.out.println("finished execute  time: " + (finishedTime - startTime) / 1000L + "s");
            os = response.getOutputStream();
            response.setContentType("application/vnd.ms-excel;charset=UTF-8");
            fileName = URLEncoder.encode(fileName, "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName);
            wb.write(os);
            os.flush();
            long stopTime = System.currentTimeMillis();
            System.out.println("write xlsx file time: " + (stopTime - startTime) / 1000L + "s");
        }
        catch (Exception e) {
            logger.error("\u5bfc\u51fa\u6587\u4ef6\u5931\u8d25...", (Throwable)e);
            throw new Exception(e.getMessage());
        }
        finally {
            try {
                if (os != null) {
                    os.close();
                }
            }
            catch (Exception e2) {
                logger.error("\u5bfc\u51fa\u6587\u4ef6->\u5173\u95ed\u6d41\u5931\u8d25...", (Throwable)e2);
                throw new Exception(e2.getMessage());
            }
        }
    }

    public static int getMaxSheetMaxRowNo(Workbook wb) {
        boolean isSXSS = wb instanceof SXSSFWorkbook;
        int sheetMaxRowNo = isSXSS ? 100000 : 60000;
        return sheetMaxRowNo;
    }

    private static Workbook createWorkbook(String fileName) {
        Workbook wb = ".xlsx".equals(fileName.trim().substring(fileName.indexOf("."))) ? new SXSSFWorkbook(100) : new HSSFWorkbook();
        return wb;
    }

    private static CellStyle createTitleCellStyle(Workbook wb) {
        CellStyle headerStyle = ExcelExprot.createStyleCell(wb);
        headerStyle = ExcelExprot.setCellStyleAlignment(headerStyle, HorizontalAlignment.CENTER, VerticalAlignment.CENTER);
        headerStyle = ExcelExprot.setFillBackgroundColors(headerStyle, IndexedColors.WHITE.index, IndexedColors.LIGHT_CORNFLOWER_BLUE.index, FillPatternType.SOLID_FOREGROUND);
        headerStyle.setWrapText(false);
        headerStyle.setFont(ExcelExprot.createDefaultTitleFont(wb));
        return headerStyle;
    }

    private static CellStyle createDataCellStyle(Workbook wb) {
        CellStyle headerStyle = ExcelExprot.createStyleCell(wb);
        headerStyle = ExcelExprot.setCellStyleAlignment(headerStyle, HorizontalAlignment.LEFT, VerticalAlignment.CENTER);
        headerStyle = ExcelExprot.setFillBackgroundColors(headerStyle, IndexedColors.WHITE.index, IndexedColors.WHITE.index, FillPatternType.SOLID_FOREGROUND);
        headerStyle.setWrapText(false);
        headerStyle.setFont(ExcelExprot.createDefaultFont(wb));
        return headerStyle;
    }

    public static Font createDefaultFont(Workbook wb) {
        return ExcelExprot.createDefaultFont(wb, "Arial", IndexedColors.BLACK.index, false, false, (short)11);
    }

    public static Font createDefaultTitleFont(Workbook wb) {
        return ExcelExprot.createDefaultFont(wb, "Arial", IndexedColors.BLACK.index, true, false, (short)11);
    }

    public static Font createDefaultFont(Workbook wb, String fontName, short color, boolean isBold, boolean isItalic, short height) {
        Font font = wb.createFont();
        font.setFontName(fontName);
        font.setColor(color);
        font.setBold(isBold);
        font.setItalic(isItalic);
        font.setFontHeightInPoints(height);
        return font;
    }

    public static CellStyle createStyleCell(Workbook wb) {
        CellStyle cellStyle = wb.createCellStyle();
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);
        cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
        cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
        cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
        cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
        return cellStyle;
    }

    public static CellStyle setCellStyleAlignment(CellStyle cellStyle, HorizontalAlignment halign, VerticalAlignment valign) {
        cellStyle.setAlignment(halign);
        cellStyle.setVerticalAlignment(valign);
        return cellStyle;
    }

    public static CellStyle setCellFormat(CreationHelper helper, CellStyle cellStyle, String fmt) {
        cellStyle.setDataFormat(helper.createDataFormat().getFormat(fmt));
        return cellStyle;
    }

    public static CellStyle setFillBackgroundColors(CellStyle cellStyle, short bg, short fg, FillPatternType fp) {
        cellStyle.setFillBackgroundColor(bg);
        cellStyle.setFillForegroundColor(fg);
        cellStyle.setFillPattern(fp);
        return cellStyle;
    }

    public static void createRowData(Row currentRow, CreationHelper helper, List<Object> values, CellStyle cellStyle, ExcelCallBack callBack) throws Exception {
        if (values != null && values.size() > 0) {
            int i = 0;
            for (Object value : values) {
                Cell cell = currentRow.createCell(i);
                currentRow.getSheet().setColumnWidth(i, 2500);
                cell.setCellStyle(cellStyle);
                if (value instanceof String && value.toString().startsWith("Formula=>")) {
                    cell.setCellType(CellType.FORMULA);
                    String formula = value.toString();
                    formula = formula.substring("Formula=>".length(), formula.length());
                    cell.setCellFormula(formula);
                } else {
                    ExcelExprot.setValue(cell, helper, value);
                }
                if (callBack != null) {
                    callBack.execute(currentRow.getRowNum(), cell.getColumnIndex(), cell, cellStyle, value);
                }
                ++i;
            }
        }
    }

    public static void createRowData(Row currentRow, CreationHelper helper, Class<?> cls, Object value, List<String> keys, CellStyle cellStyle, ExcelCallBack callBack, Map<String, ExcelModel.BodyDataFormatter> formatterInfo) throws Exception {
        if (value != null && keys != null) {
            ArrayList<Object> values = new ArrayList<Object>();
            if ("java.util.Map".equals(cls.getName())) {
                Map map = (Map)value;
                for (String key : keys) {
                    if (key.startsWith("Formula=>")) {
                        values.add(key);
                        continue;
                    }
                    Object v = map.get(key);
                    v = ExcelExprot.format(key, v, formatterInfo);
                    values.add(v);
                }
            } else {
                for (String key : keys) {
                    if (key.startsWith("Formula=>")) {
                        values.add(key);
                        continue;
                    }
                    String methodName = "get" + key.substring(0, 1).toUpperCase() + key.substring(1);
                    Method met = cls.getMethod(methodName, new Class[0]);
                    Object v = met.invoke(value, new Object[0]);
                    v = ExcelExprot.format(key, v, formatterInfo);
                    values.add(v);
                }
            }
            ExcelExprot.createRowData(currentRow, helper, values, cellStyle, callBack);
        }
    }

    private static Object format(String key, Object value, Map<String, ExcelModel.BodyDataFormatter> formatterInfo) {
        ExcelModel.BodyDataFormatter bodyDataFormatter;
        if (formatterInfo != null && (bodyDataFormatter = formatterInfo.get(key)) != null) {
            value = bodyDataFormatter.format(key, value);
        }
        return value;
    }

    public static void mergeRegion(Sheet sheet, int rowstart, int rowend, int colstart, int colend) {
        CellRangeAddress cellRangeAddress = new CellRangeAddress(rowstart, rowend, colstart, colend);
        sheet.addMergedRegion(cellRangeAddress);
    }

    private static void setValue(Cell cell, CreationHelper helper, Object value) {
        if (value != null) {
            if (value instanceof Integer) {
                cell.setCellValue((double)((Integer)value).intValue());
            } else if (value instanceof Float) {
                cell.setCellValue(helper.createRichTextString(String.valueOf((Float)value)));
            } else if (value instanceof Double) {
                cell.setCellValue(((Double)value).doubleValue());
            } else if (value instanceof BigDecimal) {
                cell.setCellValue(((BigDecimal)value).doubleValue());
            } else if (value instanceof Long) {
                cell.setCellValue((double)((Long)value).longValue());
            } else if (value instanceof Boolean) {
                cell.setCellValue(helper.createRichTextString(String.valueOf((Boolean)value)));
            } else if (value instanceof Date) {
                cell.setCellValue(helper.createRichTextString(sdf.format((Date)value)));
            } else {
                cell.setCellValue(helper.createRichTextString(value.toString()));
            }
        } else {
            cell.setCellValue(helper.createRichTextString(""));
        }
    }

    public static int excelColStrToNum(String colStr, int length) {
        int num = 0;
        int result = 0;
        for (int i = 0; i < length; ++i) {
            char ch = colStr.charAt(length - i - 1);
            num = ch - 65 + 1;
            num = (int)((double)num * Math.pow(26.0, i));
            result += num;
        }
        return result;
    }

    public static String excelColIndexToStr(int columnIndex) {
        if (columnIndex <= 0) {
            return null;
        }
        String columnStr = "";
        --columnIndex;
        do {
            if (columnStr.length() > 0) {
                --columnIndex;
            }
            columnStr = (char)(columnIndex % 26 + 65) + columnStr;
        } while ((columnIndex = (columnIndex - columnIndex % 26) / 26) > 0);
        return columnStr;
    }

    private static void createCell(ExcelModel excelModel, Boolean cbFlag, Row row, int rowcursor, int columncursor, Object value) {
        if (value != null) {
            Cell cell = row.createCell(columncursor);
            try {
                if ("java.util.Date".equals(value.getClass().getName())) {
                    SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    cell.setCellValue(df.format((Date)value));
                } else if ("boolean".equals(value.getClass().getName()) || "java.lang.Boolean".equals(value.getClass().getName())) {
                    cell.setCellValue(Double.valueOf(value.toString()).doubleValue());
                } else {
                    cell.setCellValue(value.toString());
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            if (cbFlag.booleanValue()) {
                try {
                    excelModel.getCallBack().execute(rowcursor, columncursor, cell, null, value);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void exportExcel(HttpServletResponse response, List<ListBoxVO> listBoxVO, String fileName, ExcelModel ... excelModels) throws Exception {
        ServletOutputStream os = null;
        Workbook wb = null;
        Sheet st = null;
        try {
            os = response.getOutputStream();
            wb = ".xlsx".equals(fileName.trim().substring(fileName.indexOf("."))) ? new XSSFWorkbook() : new HSSFWorkbook();
            for (ExcelModel excelModel : excelModels) {
                st = excelModel.getSheetName() != null && excelModel.getSheetName().trim().length() != 0 ? wb.createSheet(excelModel.getSheetName()) : wb.createSheet();
                CellStyle styleBlueFontNotWrap = wb.createCellStyle();
                XSSFDataFormat format = (XSSFDataFormat)wb.createDataFormat();
                styleBlueFontNotWrap.setDataFormat(format.getFormat("@"));
                Boolean cbFlag = excelModel.getCallBack() != null;
                Row row = null;
                Cell cell = null;
                int rowcursor = 0;
                int columncursor = 0;
                row = st.createRow(rowcursor);
                row.setHeight((short)500);
                for (int i = 0; i < excelModel.getHeaderList().size(); ++i) {
                    st.setColumnWidth(i, 7000);
                    columncursor = i;
                    String value = excelModel.getHeaderList().get(i);
                    cell = row.createCell(columncursor);
                    cell.setCellValue(value);
                    cell.setCellStyle(styleBlueFontNotWrap);
                    if (!cbFlag.booleanValue()) continue;
                    excelModel.getCallBack().execute(rowcursor, columncursor, cell, styleBlueFontNotWrap, value);
                }
                ++rowcursor;
                List<?> datas = excelModel.getDatas();
                if (datas == null || datas.size() <= 0) continue;
                while (datas.size() + 1 != rowcursor) {
                    row = st.createRow(rowcursor);
                    Class<?> cls = excelModel.getDataCls();
                    if ("java.util.Map".equals(cls.getName())) {
                        Map map = (Map)datas.get(rowcursor - 1);
                        for (int i = 0; i < excelModel.getBodys().size(); ++i) {
                            columncursor = i;
                            Object value = map.get(excelModel.getBodys().get(i));
                            ExcelExprot.createCell(excelModel, cbFlag, row, rowcursor, columncursor, value);
                        }
                    } else {
                        Object obj = datas.get(rowcursor - 1);
                        List<String> bodys = excelModel.getBodys();
                        for (int i = 0; i < bodys.size(); ++i) {
                            columncursor = i;
                            String methodName = "get" + bodys.get(i).substring(0, 1).toUpperCase() + bodys.get(i).substring(1);
                            Method met = cls.getMethod(methodName, new Class[0]);
                            Object value = met.invoke(obj, new Object[0]);
                            ExcelExprot.createCell(excelModel, cbFlag, row, rowcursor, columncursor, value);
                        }
                    }
                    ++rowcursor;
                }
            }
            response.setContentType("application/msexcel;charset=UTF-8");
            fileName = URLEncoder.encode(fileName, "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName);
            response.addHeader("Pargam", "no-cache");
            response.addHeader("Cache-Control", "no-cache");
            XSSFCellStyle textStyle = (XSSFCellStyle)wb.createCellStyle();
            XSSFDataFormat format = (XSSFDataFormat)wb.createDataFormat();
            textStyle.setDataFormat(format.getFormat("@"));
            for (int i = 0; i < 101; ++i) {
                Row row = st.createRow(i + 1);
                for (int j = 0; j < 10; ++j) {
                    Cell cell = row.createCell(j);
                    cell.setCellStyle((CellStyle)textStyle);
                    cell.setCellType(1);
                }
            }
            if (listBoxVO.size() > 0) {
                for (ListBoxVO lbvo : listBoxVO) {
                    String[] textListTemp = lbvo.getTextList();
                    if (".xls".equals(fileName.trim().substring(fileName.indexOf(".")))) {
                        st = ExcelExprot.setHSSFValidation(st, textListTemp, lbvo.getStartRow(), lbvo.getEndRow(), lbvo.getStartCol(), lbvo.getEndCol());
                    }
                    if (!".xlsx".equals(fileName.trim().substring(fileName.indexOf(".")))) continue;
                    st = ExcelExprot.setXSSFValidate((XSSFSheet)st, textListTemp, lbvo.getStartRow(), lbvo.getEndRow(), lbvo.getStartCol(), lbvo.getEndCol());
                }
            }
            wb.write((OutputStream)os);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            try {
                if (os != null) {
                    os.close();
                }
            }
            catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static Sheet setHSSFValidation(Sheet st, String[] textlist, int firstRow, int endRow, int firstCol, int endCol) {
        DVConstraint constraint = DVConstraint.createExplicitListConstraint((String[])textlist);
        CellRangeAddressList regions = new CellRangeAddressList(firstRow, endRow, firstCol, endCol);
        HSSFDataValidation data_validation_list = new HSSFDataValidation(regions, (DataValidationConstraint)constraint);
        st.addValidationData((DataValidation)data_validation_list);
        return st;
    }

    public static XSSFSheet setXSSFValidate(XSSFSheet sheet, String[] textlist, int beginRow, int endRow, int beginCol, int endCol) {
        XSSFDataValidationHelper helper = new XSSFDataValidationHelper(sheet);
        DataValidationConstraint constraint = helper.createExplicitListConstraint(textlist);
        CellRangeAddressList regions = new CellRangeAddressList(beginRow, endRow, beginCol, endCol);
        XSSFDataValidationHelper dataValidationHelper = new XSSFDataValidationHelper(sheet);
        DataValidation dataValidation = dataValidationHelper.createValidation(constraint, regions);
        sheet.addValidationData(dataValidation);
        return sheet;
    }

    public static void test(String[] args) throws Exception {
        String formula = "Formula=>=ROW()-2";
        formula = formula.substring("Formula=>".length(), formula.length());
        System.err.println(formula);
        System.err.println("=SUM(INDIRECT(\"" + ExcelExprot.excelColIndexToStr(6) + "\"&ROW()&\":" + ExcelExprot.excelColIndexToStr(10) + "\"&ROW()))");
        HashMap<String, Object> data1 = new HashMap<String, Object>();
        data1.put("cityName", "\u957f\u5b89\u533a");
        data1.put("showCode", "2017");
        data1.put("parkName", "\u6d4b\u8bd5\u505c\u8f66\u573a");
        data1.put("totalSpace", BigDecimal.valueOf(100L));
        data1.put("day1", BigDecimal.valueOf(100L));
        data1.put("day2", BigDecimal.valueOf(23L));
        data1.put("day3", BigDecimal.valueOf(12L));
        data1.put("day4", BigDecimal.valueOf(56L));
        data1.put("day5", BigDecimal.valueOf(90L));
        HashMap<String, Object> data2 = new HashMap<String, Object>();
        data2.put("cityName", "\u957f\u5b89\u533a");
        data2.put("showCode", "20198");
        data2.put("parkName", "\u4e2d\u5173\u6751\u5927\u53a6");
        data2.put("totalSpace", 100);
        data2.put("day1", BigDecimal.valueOf(100L));
        data2.put("day2", BigDecimal.valueOf(23L));
        data2.put("day3", BigDecimal.valueOf(12L));
        data2.put("day4", BigDecimal.valueOf(56L));
        data2.put("day5", BigDecimal.valueOf(90L));
        ArrayList<HashMap<String, Object>> list = new ArrayList<HashMap<String, Object>>();
        list.add(data1);
        list.add(data2);
        ExcelModel excelModel = new ExcelModel();
        StringBuffer header1 = new StringBuffer("\u667a\u6167\u6cca\u8f66\u5404\u505c\u8f66\u6536\u8d39\u660e\u7ec6\u8868, , , , ,");
        StringBuffer header2 = new StringBuffer("\u5e8f\u53f7,\u6240\u5c5e\u533a\u57df,\u8f66\u573a\u7f16\u53f7,\u505c\u8f66\u573a\u540d\u79f0,\u8f66\u4f4d\u6570");
        ArrayList<String> headerList = new ArrayList<String>();
        ArrayList<String> bodyList = new ArrayList<String>();
        bodyList.add("Formula=>ROW()-2");
        bodyList.add("cityName");
        bodyList.add("showCode");
        bodyList.add("parkName");
        bodyList.add("totalSpace");
        SimpleDateFormat formater = new SimpleDateFormat("yyyy-MM-dd");
        String startTimeStr = "2017-05-23";
        String endTimeStr = "2017-06-30";
        Date dateBegin = formater.parse(startTimeStr);
        Date dateEnd = formater.parse(endTimeStr);
        ArrayList<String> dates = new ArrayList<String>();
        Calendar ca = Calendar.getInstance();
        int index = 1;
        while (dateBegin.compareTo(dateEnd) <= 0) {
            String date = formater.format(dateBegin);
            header1 = header1.append(" ,");
            dates.add(date);
            header2 = header2.append(",").append(date);
            bodyList.add("day" + index);
            ca.setTime(dateBegin);
            ca.add(5, 1);
            dateBegin = ca.getTime();
            ++index;
        }
        System.err.println(index);
        if (index > 41) {
            throw new Exception("\u8d85\u8fc7\u56db\u5341\u5929\u4e86");
        }
        header1 = header1.append(" ,");
        header2 = header2.append(",").append("\u5408\u8ba1");
        String crossSumFormula = "SUM(INDIRECT(\"" + ExcelExprot.excelColIndexToStr(6) + "\"&ROW()&\":" + ExcelExprot.excelColIndexToStr(10) + "\"&ROW()))";
        bodyList.add("Formula=>" + crossSumFormula);
        headerList.add(header1.toString());
        headerList.add(header2.toString());
        final int columns = bodyList.size();
        final int dataRows = list.size();
        final int headerRows = headerList.size();
        excelModel.setHeaderList(headerList);
        excelModel.setSheetName("\u6d4b\u8bd5");
        excelModel.setDatas(list);
        excelModel.setBodys(bodyList);
        excelModel.setDataCls(Map.class);
        excelModel.setCallBack(new ExcelCallBack(){

            @Override
            public void execute(int row, int column, Cell cell, CellStyle cellStyle, Object value) throws Exception {
                System.err.println("row:" + row + "column" + column);
                if (row == 0 && column == columns - 1) {
                    System.err.println("\u5f00\u59cb\u5408\u5e76\u5355\u5143\u683c");
                    ExcelExprot.mergeRegion(cell.getSheet(), row, row, 0, column);
                }
                if (row == headerRows + dataRows - 1 && column == columns - 1) {
                    Sheet sheet = cell.getSheet();
                    Workbook webwork = sheet.getWorkbook();
                    System.err.println("\u6700\u540e\u4e00\u884c\u4e86\u3002\u3002\u3002\u3002");
                    Row sumRow = sheet.createRow(row + 1);
                    ArrayList<Object> values = new ArrayList<Object>();
                    for (int i = 1; i <= columns; ++i) {
                        if (i == 1) {
                            values.add("\u5408\u8ba1:");
                            continue;
                        }
                        if (i > 5) {
                            values.add("Formula=>SUM(" + ExcelExprot.excelColIndexToStr(i) + (headerRows + 1) + ":" + ExcelExprot.excelColIndexToStr(i) + (row + 1) + ")");
                            continue;
                        }
                        values.add("");
                    }
                    ExcelExprot.createRowData(sumRow, webwork.getCreationHelper(), values, cellStyle, this);
                }
                if (row == headerRows + dataRows && column == columns - 1) {
                    ExcelExprot.mergeRegion(cell.getSheet(), row, row, 0, 4);
                    cellStyle = ExcelExprot.setCellStyleAlignment(cellStyle, HorizontalAlignment.CENTER, VerticalAlignment.CENTER);
                    cell.setCellStyle(cellStyle);
                }
            }
        });
        long startTime = System.currentTimeMillis();
        ExcelExprot.exportExcel(null, "d://excel_template.xlsx", excelModel);
        long endTime = System.currentTimeMillis();
        System.out.println("time: " + (endTime - startTime) / 1000L + " s");
    }
}

