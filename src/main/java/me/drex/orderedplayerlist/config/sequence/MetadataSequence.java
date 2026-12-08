package me.drex.orderedplayerlist.config.sequence;

import me.drex.orderedplayerlist.config.sequence.util.ComparisonMode;
import net.fabricmc.fabric.api.permission.v1.PermissionNode;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

public class MetadataSequence extends AbstractSequence {

    public static final Identifier ID = Identifier.withDefaultNamespace("metadata");
    private final Identifier key;

    public MetadataSequence(@NotNull Identifier key, boolean reversed, ComparisonMode<?> mode) {
        super(reversed, mode);
        this.key = key;
    }

    @Override
    protected String getStringRepresentation(ServerPlayer player) {
        PermissionNode<String> node = PermissionNode.ofString(key);
        return player.checkPermission(node, "");
    }
}
