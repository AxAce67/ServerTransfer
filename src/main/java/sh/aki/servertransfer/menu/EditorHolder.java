package sh.aki.servertransfer.menu;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

import java.util.UUID;

/** Marks an inventory as the layout editor. */
final class EditorHolder implements InventoryHolder {

    final UUID viewer;
    final int rows;
    final long revision;
    Inventory inventory;

    EditorHolder(UUID viewer, int rows, long revision) {
        this.viewer = viewer;
        this.rows = rows;
        this.revision = revision;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
