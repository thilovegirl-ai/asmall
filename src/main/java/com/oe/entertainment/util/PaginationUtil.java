package com.oe.entertainment.util;

public class PaginationUtil {
    public static final int CLIENT_PAGE_SIZE = 6;
    public static final int ADMIN_PAGE_SIZE = 10;
    
    public static int getOffset(int page, int pageSize) {
        return (page - 1) * pageSize;
    }
    
    public static int getTotalPages(int totalItems, int pageSize) {
        if (totalItems == 0) return 0;
        return (int) Math.ceil((double) totalItems / pageSize);
    }
    
    public static int getPageFromRequest(String pageParam) {
        if (pageParam == null || pageParam.isEmpty()) {
            return 1;
        }
        try {
            int page = Integer.parseInt(pageParam);
            return page < 1 ? 1 : page;
        } catch (NumberFormatException e) {
            return 1;
        }
    }
}