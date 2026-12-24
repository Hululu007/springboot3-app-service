package com.player.music.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * 上报播放时长入参（播完 / 切歌 / 退出 App 时调用）。
 * recordId 来自 insertMusicRecord 返回的 data.id。
 */
@Data
@ToString
public class MusicRecordDurationEntity {

    @Schema(description = "播放记录ID（insertMusicRecord 返回的 data.id）")
    private Long recordId;

    @Schema(description = "本次播放时长（秒）")
    private Integer playDuration;
}
