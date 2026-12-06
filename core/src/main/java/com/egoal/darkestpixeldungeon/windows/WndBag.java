/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015  Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2016 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */
package com.egoal.darkestpixeldungeon.windows;

import com.badlogic.gdx.Input;
import com.watabou.input.Keys;

import com.watabou.utils.RectF;
import com.watabou.utils.DeviceCompat;

import com.egoal.darkestpixeldungeon.Assets;
import com.egoal.darkestpixeldungeon.DarkestPixelDungeon;
import com.egoal.darkestpixeldungeon.Dungeon;
import com.egoal.darkestpixeldungeon.actors.hero.Belongings;
import com.egoal.darkestpixeldungeon.actors.hero.Hero;
import com.egoal.darkestpixeldungeon.items.EquipableItem;
import com.egoal.darkestpixeldungeon.items.Item;
import com.egoal.darkestpixeldungeon.items.armor.Armor;
import com.egoal.darkestpixeldungeon.items.bags.ArmorBag;
import com.egoal.darkestpixeldungeon.items.bags.ArtifactBag;
import com.egoal.darkestpixeldungeon.items.bags.Bag;
import com.egoal.darkestpixeldungeon.items.bags.FoodBag;
import com.egoal.darkestpixeldungeon.items.bags.HatBag;
import com.egoal.darkestpixeldungeon.items.bags.MissileBag;
import com.egoal.darkestpixeldungeon.items.bags.PotionBandolier;
import com.egoal.darkestpixeldungeon.items.bags.ParticlePlayerBag;
import com.egoal.darkestpixeldungeon.items.bags.ShaderPlayerBag;
import com.egoal.darkestpixeldungeon.items.bags.RingBag;
import com.egoal.darkestpixeldungeon.items.bags.ScrollHolder;
import com.egoal.darkestpixeldungeon.items.bags.SeedPouch;
import com.egoal.darkestpixeldungeon.items.bags.SkillTree;
import com.egoal.darkestpixeldungeon.items.bags.WandHolster;
import com.egoal.darkestpixeldungeon.items.bags.WeaponBag;
import com.egoal.darkestpixeldungeon.items.food.Blandfruit;
import com.egoal.darkestpixeldungeon.items.food.Food;
import com.egoal.darkestpixeldungeon.items.food.MysteryMeat;
import com.egoal.darkestpixeldungeon.items.food.Wine;
import com.egoal.darkestpixeldungeon.items.potions.Potion;
import com.egoal.darkestpixeldungeon.items.rings.Ring;
import com.egoal.darkestpixeldungeon.items.scrolls.Scroll;
import com.egoal.darkestpixeldungeon.items.unclassified.FishBone;
import com.egoal.darkestpixeldungeon.items.unclassified.Gold;
import com.egoal.darkestpixeldungeon.items.unclassified.GoldenClaw;
import com.egoal.darkestpixeldungeon.items.unclassified.Honeypot;
import com.egoal.darkestpixeldungeon.items.wands.Wand;
import com.egoal.darkestpixeldungeon.items.weapon.Weapon;
import com.egoal.darkestpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.egoal.darkestpixeldungeon.items.weapon.missiles.Boomerang;
import com.egoal.darkestpixeldungeon.messages.Messages;
import com.egoal.darkestpixeldungeon.plants.Plant;
import com.egoal.darkestpixeldungeon.scenes.GameScene;
import com.egoal.darkestpixeldungeon.scenes.PixelScene;
import com.egoal.darkestpixeldungeon.sprites.ItemSprite;
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet;
import com.egoal.darkestpixeldungeon.ui.Icons;
import com.egoal.darkestpixeldungeon.ui.ItemSlot;
import com.egoal.darkestpixeldungeon.ui.QuickSlotButton;
import com.watabou.gltextures.TextureCache;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Image;
import com.watabou.noosa.RenderedText;
import com.watabou.noosa.audio.Sample;

import java.util.ArrayList;

public class WndBag extends WndPagedTabbed {

    private final ArrayList<ItemButton> itemButtons = new ArrayList<>();
    private int selectedItem = 0;

    @Override
    public boolean onSignal(Keys.Key key) {
        if (DeviceCompat.isDesktop() && key.pressed && !itemButtons.isEmpty()) {
            int next = selectedItem;
            switch (key.code) {
                case Input.Keys.LEFT: next--; break;
                case Input.Keys.RIGHT: next++; break;
                case Input.Keys.UP: next -= nCols; break;
                case Input.Keys.DOWN: next += nCols; break;
                case Input.Keys.ENTER:
                    itemButtons.get(selectedItem).onClick();
                    return true;
                default: break;
            }
            if (next != selectedItem && next >= 0 && next < itemButtons.size()) {
                selectedItem = next;
                for (ItemButton button : itemButtons) {
                    button.focused = false;
                    button.refreshFocus();
                }
                itemButtons.get(selectedItem).focused = true;
                itemButtons.get(selectedItem).refreshFocus();
                return true;
            }
        }
        if (key.pressed && key.code >= Input.Keys.F1 && key.code <= Input.Keys.F12) {
            int index = key.code - Input.Keys.F1;
            if (index < tabs.size()) {
                // Match mouse tab behavior: rebuild the window for the selected bag.
                onClick(tabs.get(index));
                return true;
            }
        }
        return super.onSignal(key);
    }

    public static enum Mode {
        ALL,
        UNIDENTIFED,
        UNIDED_OR_CURSED,
        UPGRADEABLE,
        QUICKSLOT,
        FOR_SALE,
        WEAPON,
        ARMOR,
        ENCHANTABLE,
        WAND,
        SEED,
        FOOD,
        POTION,
        SCROLL,
        RING,
        EQUIPMENT,
        ALCHEMY,
        SMEARABLE
    }

    protected static final int COLS_P = 5;
    protected static final int COLS_L = 7;

    protected static final int SLOT_SIZE = 22;
    protected static final int SLOT_MARGIN = 1;

    protected static final int TITLE_HEIGHT = 12;

    private Listener listener;
    private Filter filter = null;// compatible for  lambda

    // the bag whose window this is; placed as its own first slot when it is not the root backpack
    private Bag openedBag;

    private WndBag.Mode mode;
    private String title;

    private int nCols;
    private int nRows;

    protected int count;
    protected int col;
    protected int row;

    private static Mode lastMode;
    private static Bag lastBag;
    private static Filter lastFilter;
    private static WndBag lastInstance;

    public WndBag(Bag bag, Listener listener, Mode mode, String title) {
        super();

        create(bag, listener, mode, null, title);
    }

    public WndBag(Bag bag, Listener listener, String title, Filter filter) {
        super();

        create(bag, listener, Mode.ALL, filter, title);
    }

    // second stage constructor...
    private void create(Bag bag, Listener listener, Mode mode, Filter filter, String title) {
        this.listener = listener;
        this.mode = mode;
        this.filter = filter;
        this.title = title;

        lastMode = mode;
        lastFilter = filter;
        lastBag = bag;

        openedBag = bag;

        if (lastInstance != null && lastInstance.parent != null) lastInstance.hide();
        lastInstance = this;

        nCols = DarkestPixelDungeon.landscape() ? COLS_L : COLS_P;
        // +6+1 equipments and gold
        int bagSlots = Math.max(Belongings.BACKPACK_SIZE, bag.getSize());
        nRows = (bagSlots + 6 + 1) / nCols +
                ((bagSlots + 6 + 1) % nCols > 0 ? 1 : 0);

        int slotsWidth = SLOT_SIZE * nCols + SLOT_MARGIN * (nCols - 1);
        int slotsHeight = SLOT_SIZE * nRows + SLOT_MARGIN * (nRows - 1);

        RenderedText txtTitle = PixelScene.renderText(title != null ? title :
                Messages.titleCase(bag.name()), 9);
        txtTitle.hardlight(TITLE_COLOR);
        txtTitle.x = (int) (slotsWidth - txtTitle.width()) / 2;
        txtTitle.y = (int) (TITLE_HEIGHT - txtTitle.height()) / 2;
        add(txtTitle);

        placeItems(bag);

        resize(slotsWidth, slotsHeight + TITLE_HEIGHT);

        Belongings stuff = Dungeon.INSTANCE.getHero().getBelongings();
        ArrayList<Bag> bags = new ArrayList<>();
        bags.add(stuff.getBackpack());

        Class<?>[] bagOrder = {
                SeedPouch.class,
                ScrollHolder.class,
                PotionBandolier.class,
                WandHolster.class,
                HatBag.class,
                FoodBag.class,
                WeaponBag.class,
                MissileBag.class,
                ArmorBag.class,
                ArtifactBag.class,
                RingBag.class,
                ParticlePlayerBag.class,
                ShaderPlayerBag.class,
                SkillTree.class
        };
        for (Class<?> cls : bagOrder) {
            for (Item item : stuff.getBackpack().getItems()) {
                if (cls.isInstance(item)) {
                    bags.add((Bag) item);
                }
            }
        }

        Tab selectedTab = null;
        for (Bag b : bags) {
            if (b != null) {
                BagTab tab = new BagTab(b);
                add(tab);
                tab.select(b == bag);
                if (b == bag) selectedTab = tab;
            }
        }

        focusPageOf(selectedTab);
    }

    public static WndBag lastBag(Listener listener, Mode mode, String title) {

        if ((mode == lastMode || mode == Mode.FOR_SALE) && lastBag != null &&
                Dungeon.INSTANCE.getHero().getBelongings().getBackpack().contains(lastBag)) {
            return new WndBag(lastBag, listener, mode, title);
        } else {
            return new WndBag(Dungeon.INSTANCE.getHero().getBelongings().getBackpack(), listener, mode, title);
        }
    }

    public static WndBag getBag(Class<? extends Bag> bagClass, Listener
            listener, Mode mode, String title) {
        Bag bag = Dungeon.INSTANCE.getHero().getBelongings().getItem(bagClass);
        return bag != null ?
                new WndBag(bag, listener, mode, title) :
                lastBag(listener, mode, title);
    }

    protected void placeItems(Bag container) {

        // Equipped items
        Belongings stuff = Dungeon.INSTANCE.getHero().getBelongings();
        placeItem(stuff.getWeapon() != null ? stuff.getWeapon() : new Placeholder
                (ItemSpriteSheet.WEAPON_HOLDER));
        placeItem(stuff.getArmor() != null ? stuff.getArmor() : new Placeholder
                (ItemSpriteSheet.ARMOR_HOLDER));
        placeItem(stuff.getHelmet() != null ? stuff.getHelmet() : new Placeholder
                (ItemSpriteSheet.HELMET_HOLDER));
        placeItem(stuff.getMisc1() != null ? stuff.getMisc1() : new Placeholder
                (ItemSpriteSheet.RING_HOLDER));
        placeItem(stuff.getMisc2() != null ? stuff.getMisc2() : new Placeholder
                (ItemSpriteSheet.RING_HOLDER));
        placeItem(stuff.getMisc3() != null ? stuff.getMisc3() : new Placeholder
                (ItemSpriteSheet.RING_HOLDER));

        boolean backpack = (container == Dungeon.INSTANCE.getHero().getBelongings().getBackpack());

        //container itself is the 1st item if it is not the root backpack
        if(!backpack) {
            placeItem(container);
            count--; 
        }
        // Items in the bag
        // todo: fix the size bug because of golden-claw
        Item goldClaw = null;
        for (Item item : container.getItems()) {
            if (item instanceof GoldenClaw) {
                goldClaw = item;
                continue;
            }

            if (item instanceof Bag) continue; // ignore bag.

            placeItem(item);
        }

        // Free Space
        int totalSlots = nCols * nRows;
        int reserved = backpack ? 2 : 0;   // gold + goldclaw occupy last 2 slots
        while (itemButtons.size() < totalSlots - reserved) {
            placeItem(null);
        }

        // Gold
        if (backpack) {
            row = nRows - 1;
            col = nCols - 2;
            placeItem(goldClaw);

            row = nRows - 1;
            col = nCols - 1;
            placeItem(new Gold(Dungeon.INSTANCE.getGold(), false));
        }
    }

    protected void placeItem(final Item item) {

        int x = col * (SLOT_SIZE + SLOT_MARGIN);
        int y = TITLE_HEIGHT + row * (SLOT_SIZE + SLOT_MARGIN);

        ItemButton button = new ItemButton(item);
        button.setPos(x, y);
        add(button);
        itemButtons.add(button);
        if (itemButtons.size() == 1) button.focused = true;

        if (++col >= nCols) {
            col = 0;
            row++;
        }

        count++;
    }

    @Override
    public void onMenuPressed() {
        if (listener == null) {
            hide();
        }
    }

    @Override
    public void onBackPressed() {
        if (listener != null) {
            listener.onSelect(null);
        }
        super.onBackPressed();
    }

    @Override
    public void onClick(Tab tab) {
        hide();
        if (filter != null) GameScene.show(() -> new WndBag(((BagTab) tab).bag, listener, title, filter));
        else GameScene.show(() -> new WndBag(((BagTab) tab).bag, listener, mode, title));
    }

    @Override
    protected int tabHeight() {
        return 20;
    }

    @Override
    public void hide() {
        if (lastInstance == this) lastInstance = null;
        super.hide();
    }

    private class BagTab extends Tab {

        private Image icon;

        private Bag bag;

        public BagTab(Bag bag) {
            super();

            this.bag = bag;

            icon = icon();
            add(icon);
        }

        @Override
        protected void select(boolean value) {
            super.select(value);
            icon.am = selected ? 1.0f : 0.6f;
        }

        @Override
        protected void layout() {
            super.layout();

            icon.copy(icon());
            icon.x = x + (width - icon.width) / 2;
            icon.y = y + (height - icon.height) / 2 - 2 - (selected ? 0 : 1);
            if (!selected && icon.y < y + CUT) {
                RectF frame = icon.frame();
                frame.top += (y + CUT - icon.y) / icon.texture.height;
                icon.frame(frame);
                icon.y = y + CUT;
            }
        }

        private Image icon() {
            if (bag instanceof SeedPouch) {
                return Icons.Companion.get(Icons.SEED_POUCH);
            } else if (bag instanceof ScrollHolder) {
                return Icons.Companion.get(Icons.SCROLL_HOLDER);
            } else if (bag instanceof WandHolster) {
                return Icons.Companion.get(Icons.WAND_HOLSTER);
            } else if (bag instanceof PotionBandolier) {
                return Icons.Companion.get(Icons.POTION_BANDOLIER);
            } else if (bag instanceof HatBag) {
                return new ItemSprite(ItemSpriteSheet.STRAW_HAT, null);
            } else if (bag instanceof FoodBag) {
                return new ItemSprite(ItemSpriteSheet.RATION, null);
            } else if (bag instanceof WeaponBag) {
                return new ItemSprite(ItemSpriteSheet.GLAIVE, null);
            } else if (bag instanceof MissileBag) {
                return new ItemSprite(ItemSpriteSheet.INCENDIARY_DART, null);
            } else if (bag instanceof ArmorBag) {
                return new ItemSprite(ItemSpriteSheet.ARMOR_PLATE, null);
            } else if (bag instanceof ArtifactBag) {
                return new ItemSprite(ItemSpriteSheet.ARTIFACT_HORN4, null);
            } else if (bag instanceof RingBag) {
                return new ItemSprite(ItemSpriteSheet.RING_RUBY, null);
            } else if (bag instanceof ParticlePlayerBag) {
                return new ItemSprite(ItemSpriteSheet.DUST, null);
            } else if (bag instanceof ShaderPlayerBag) {
                return new ItemSprite(ItemSpriteSheet.WAND_PRISMATIC_LIGHT, null);
            } else if (bag instanceof SkillTree) {
                return Icons.Companion.get(Icons.SKILL_TREE);
            } else {
                return Icons.Companion.get(Icons.BACKPACK);
            }
        }
    }

    private static class Placeholder extends Item {
        {
            setName("");
        }

        public Placeholder(int image) {
            this.setImage(image);
        }

        @Override
        public boolean isIdentified() {
            return true;
        }

        @Override
        public boolean isEquipped(Hero hero) {
            return true;
        }
    }

    private class ItemButton extends ItemSlot {

        private static final int NORMAL = 0x9953564D;
        private static final int EQUIPPED = 0x9991938C;

        private Item item;
        private ColorBlock bg;
        private boolean focused;

        public ItemButton(Item item) {

            super(item);

            this.item = item;
            if (item instanceof Gold) {
                bg.visible = false;
            }

            width = height = SLOT_SIZE;
        }

        @Override
        protected void createChildren() {
            bg = new ColorBlock(SLOT_SIZE, SLOT_SIZE, NORMAL);
            add(bg);

            super.createChildren();
        }

        @Override
        protected void layout() {
            bg.x = x;
            bg.y = y;

            super.layout();
            refreshFocus();
        }

        private void refreshFocus() {
            if (bg != null) bg.brightness(focused && DeviceCompat.isDesktop() ? 1.35f : 1f);
        }

        @Override
        public void item(Item item) {

            super.item(item);
            if (item != null) {

                bg.texture(TextureCache.createSolid(item.isEquipped(Dungeon.INSTANCE.getHero()) ?
                        EQUIPPED : NORMAL));
                if (item.getCursed() && item.getCursedKnown()) {
                    bg.ra = +0.3f;
                    bg.ga = -0.15f;
                } else if (!item.isIdentified()) {
                    //^ not identified, but mark if cursedKnown
                    if ((item instanceof EquipableItem || item instanceof Wand) && item.getCursedKnown())
                        bg.ba = 0.3f;
                    else {
                        bg.ra = 0.3f;
                        bg.ba = 0.3f;
                    }
                }

                if (item.name().equals("")) {
                    enable(false);
                } else {
                    enable(filter != null ? filter.enable(item) : filterByMode(item));
                    //extra logic for cursed weapons or armor
                    if (!active && mode == Mode.UNIDED_OR_CURSED) {
                        if (item instanceof Weapon) {
                            Weapon w = (Weapon) item;
                            enable(w.hasCurseInscription());
                        }
                        if (item instanceof Armor) {
                            Armor a = (Armor) item;
                            enable(a.hasCurseGlyph());
                        }
                    }
                }
            } else {
                bg.color(NORMAL);
            }
        }

        private boolean filterByMode(Item item) {
            return FilterByMode(item, mode);
        }

        @Override
        protected void onTouchDown() {
            bg.brightness(1.5f);
            Sample.INSTANCE.play(Assets.SND_CLICK, 0.7f, 0.7f, 1.2f);
        }

        protected void onTouchUp() {
            bg.brightness(1.0f);
        }

        @Override
        public void onClick() {
            // todo: refactor this, the gold can just be a normal item actually
            // the bag shown in its own window is not contained in itself, so it must bypass
            // the "is this item still in the bag" guard and be opened as a normal item
            boolean selfBag = (listener == null || mode == Mode.QUICKSLOT) && item == openedBag;
            if (!(item instanceof Gold) && !lastBag.contains(item)
                    && !item.isEquipped(Dungeon.INSTANCE.getHero()) && !selfBag) {

                hide();

            } else if (listener != null) {
                if (mode != Mode.FOR_SALE) hide();
                listener.onSelect(item);

            } else {

                GameScene.show(() -> new WndItem(WndBag.this, item));

            }
        }

        @Override
        protected boolean onLongClick() {
            if (listener == null && item.getDefaultAction() != null) {
                hide();
                Dungeon.INSTANCE.getQuickslot().setSlot(0, item);
                QuickSlotButton.refresh();
                return true;
            } else {
                return false;
            }
        }
    }

    public interface Listener {
        void onSelect(Item item);
    }

    public interface Filter {
        boolean enable(Item item);
    }

    //todo: refactor this
    public static boolean FilterByMode(Item item, Mode mode) {
        switch (mode) {
            case FOR_SALE:
                return item.price() > 0 && !(item.isEquipped(Dungeon.INSTANCE.getHero()) && item.getCursed()) && !(item instanceof Bag);
            case UPGRADEABLE:
                return item.isUpgradable();
            case UNIDENTIFED:
                return !item.isIdentified();
            case UNIDED_OR_CURSED:
                return (item instanceof EquipableItem || item instanceof Wand) &&
                        (!item.isIdentified() || item.getCursed());
            case QUICKSLOT:
                return item.getDefaultAction().length() > 0;
            case WEAPON:
            case SMEARABLE:
                return item instanceof MeleeWeapon || item instanceof Boomerang;
            case ARMOR:
                return item instanceof Armor;
            case ENCHANTABLE:
                return item instanceof MeleeWeapon || item instanceof Boomerang || item instanceof Armor || item instanceof Wand;
            case WAND:
                return item instanceof Wand;
            case SEED:
                return item instanceof Plant.Seed;
            case FOOD:
                return item instanceof Food;
            case POTION:
                return item instanceof Potion;
            case SCROLL:
                return item instanceof Scroll;
            case EQUIPMENT:
                return item instanceof EquipableItem;
            case RING:
                return item instanceof Ring;
            case ALCHEMY:
                return item instanceof Plant.Seed || item instanceof MysteryMeat || item instanceof FishBone ||
                        item.getClass() == Food.class ||
                        item instanceof Wine ||
                        item instanceof Honeypot.ShatteredPot ||
                        (item instanceof Blandfruit && ((Blandfruit) item).getPotionAttrib() == null);
//          case SMEARABLE:
//              return item instanceof MeleeWeapon || item instanceof Boomerang;
            case ALL:
                return true;
        }

        return false;
    }
}
