package com.player.music.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

@Data
@ToString
public class MusicRecordEntity {
    @Schema(description = "主键")
    private int id;//主键

    @Schema(description = "用户id")
    private String userId;

    @Schema(description = "平台")
    private String platform;

    @Schema(description = "设备")
    private String device;

    @Schema(description = "app版本")
    private String version;

    @Schema(description = "音乐id")
    private int musicId;

    @Schema(description = "播放时所在类别的ID（前端从分类列表进入播放时带上；不传则不写类别统计表）")
    private Integer categoryId;

    @Schema(description = "本次播放时长（秒；播完/切歌/退App时通过 updateMusicRecordPlayDuration 上报，未上报为 0）")
    private Integer playDuration;

    @Schema(description = "创建时间（播放时间）")
    private Date createTime;

    @Schema(description = "更新时间（最近上报播放时长的时间）")
    private Date updateTime;
}
