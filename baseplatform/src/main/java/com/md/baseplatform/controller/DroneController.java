package com.md.baseplatform.controller;

import com.md.baseplatform.common.AjaxResult;
import com.md.baseplatform.common.PageResult;
import com.md.baseplatform.domain.Drone;
import com.md.baseplatform.domain.DroneCreateRequest;
import com.md.baseplatform.domain.DroneUpdateRequest;
import com.md.baseplatform.domain.GeneratedDroneAttributes;
import com.md.baseplatform.service.IDroneService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 无人机 REST 接口。
 */
@Tag(name = "无人机管理", description = "无人机信息 CRUD 与属性生成")
@RestController
@RequestMapping("/api/drones")
@Validated
public class DroneController {

    private final IDroneService droneService;

    /**
     * 构造控制器。
     *
     * @param droneService 业务服务
     */
    public DroneController(IDroneService droneService) {
        this.droneService = droneService;
    }

    /**
     * 分页查询无人机列表。
     * <p>支持按型号名称或序列号进行模糊搜索，分页参数进行了安全校验：页码最小为1，页大小范围为1-100。</p>
     *
     * @param keyword  搜索关键字，匹配型号名称或序列号
     * @param pageNum  页码，从 1 开始，默认值为 1
     * @param pageSize 每页条数，范围 1-100，默认值为 10
     * @return 分页结果，包含当前页数据列表和总记录数
     */
    @Operation(summary = "分页查询无人机", description = "支持按型号或序列号模糊匹配")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "查询成功",
                    content = @Content(schema = @Schema(implementation = AjaxResult.class)))
    })
    @GetMapping
    public AjaxResult list(
            @Parameter(description = "型号/序列号关键字") @RequestParam(required = false) String keyword,
            @Parameter(description = "页码，从 1 开始", example = "1") @RequestParam(defaultValue = "1") int pageNum,
            @Parameter(description = "每页条数，最大 100", example = "10") @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Drone> page = droneService.list(keyword, pageNum, pageSize);
        return AjaxResult.success(page);
    }

    /**
     * AI 生成推荐属性（须在 /{id} 之前声明以避免路径冲突）。
     *
     * @return 推荐属性
     */
    @Operation(summary = "生成无人机推荐属性", description = "本地规则引擎生成，可替换为外部 AI 服务")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "生成成功",
                    content = @Content(schema = @Schema(implementation = GeneratedDroneAttributes.class)))
    })
    @GetMapping("/generate-attributes")
    public AjaxResult generateAttributes() {
        GeneratedDroneAttributes attrs = droneService.generateAttributes();
        return AjaxResult.success(attrs);
    }

    /**
     * 详情。
     *
     * @param id 主键
     * @return 详情
     */
    @Operation(summary = "查询无人机详情")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "查询成功"),
            @ApiResponse(responseCode = "400", description = "记录不存在")
    })
    @GetMapping("/{id}")
    public AjaxResult detail(
            @Parameter(description = "无人机主键", required = true, example = "1") @PathVariable Long id) {
        return AjaxResult.success(droneService.getById(id));
    }

    /**
     * 创建。
     *
     * @param request 创建体
     * @return 创建结果
     */
    @Operation(summary = "创建无人机")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "创建成功"),
            @ApiResponse(responseCode = "400", description = "参数校验失败")
    })
    @PostMapping
    public AjaxResult create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "创建请求体", required = true,
                    content = @Content(schema = @Schema(implementation = DroneCreateRequest.class)))
            @Valid @RequestBody DroneCreateRequest request) {
        return AjaxResult.success(droneService.create(request));
    }

    /**
     * 更新。
     *
     * @param id      主键
     * @param request 更新体
     * @return 更新结果
     */
    @Operation(summary = "更新无人机")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "更新成功"),
            @ApiResponse(responseCode = "400", description = "参数错误或记录不存在")
    })
    @PutMapping("/{id}")
    public AjaxResult update(
            @Parameter(description = "无人机主键", required = true, example = "1") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "更新请求体", required = true,
                    content = @Content(schema = @Schema(implementation = DroneUpdateRequest.class)))
            @Valid @RequestBody DroneUpdateRequest request) {
        return AjaxResult.success(droneService.update(id, request));
    }

    /**
     * 删除。
     *
     * @param id 主键
     * @return 操作结果
     */
    @Operation(summary = "删除无人机")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "删除成功"),
            @ApiResponse(responseCode = "400", description = "记录不存在")
    })
    @DeleteMapping("/{id}")
    public AjaxResult delete(
            @Parameter(description = "无人机主键", required = true, example = "1") @PathVariable Long id) {
        droneService.delete(id);
        return AjaxResult.success();
    }
}
