package cn.zonewe.permissionapprovesystem.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PageResult<T> {
   private Long total;
   private int page;
   private int size;
   private List<T> list;

   public static <T> PageResult<T> of(Long total,int page,int size,List<T> list) { return new
            PageResult(total, page, size, list); }

}
