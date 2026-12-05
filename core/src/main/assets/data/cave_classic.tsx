<?xml version="1.0" ?>
<tileset version="1.10" tiledversion="1.11.0" name="cave_classic" tilewidth="16" tileheight="16" tilecount="198" columns="22">
 <image source="../levels/cave_classic.png" width="352" height="144"/>
 <tile id="0" type="meta">
  <properties>
   <property name="category" type="string" value="meta"/>
   <property name="label" type="string" value="palette_swatch"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="1" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_tl"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="2" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_2"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="3" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_3"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="4" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_tr"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="5" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="locked_door_0"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="6" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="locked_door_1"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="7" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="wooden_door_0"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="8" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="wooden_door_1"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="9" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="open_doorway_0"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="10" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="open_doorway_1"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="11" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="cobble_dark_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="13" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="dirt_dark_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="15" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="cobble_light_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="17" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_17"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="18" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="brick_wall_18"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="19" type="pillar">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="stone_pillar_19"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="20" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="pebbles_a"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="21" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="pebbles_b"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="22" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_tl"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="23" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_23"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="24" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_24"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="25" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_25"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="26" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_tr"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="27" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="locked_door_2"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="28" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="locked_door_3"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="29" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="wooden_door_2"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="30" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="wooden_door_3"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="31" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="open_doorway_2"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="32" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="open_doorway_3"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="33" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_dark_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="34" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_dark_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="35" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_dark_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="36" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_dark_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="37" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_light_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="38" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_light_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="39" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_39"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="40" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="brick_wall_40"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="41" type="pillar">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="stone_pillar_41"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="42" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="boulder_a"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="43" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="boulder_b"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="44" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_44"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="45" type="chasm">
  <properties>
   <property name="category" type="string" value="chasm"/>
   <property name="label" type="string" value="chasm_void_45"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="-1"/>
  </properties>
 </tile>
 <tile id="46" type="chasm">
  <properties>
   <property name="category" type="string" value="chasm"/>
   <property name="label" type="string" value="chasm_void_46"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="-1"/>
  </properties>
 </tile>
 <tile id="47" type="chasm">
  <properties>
   <property name="category" type="string" value="chasm"/>
   <property name="label" type="string" value="chasm_void_47"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="-1"/>
  </properties>
 </tile>
 <tile id="48" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_48"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="49" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="locked_door_4"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="50" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="locked_door_5"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="51" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="wooden_door_4"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="52" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="wooden_door_5"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="53" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="open_doorway_4"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="54" type="door">
  <properties>
   <property name="category" type="string" value="door"/>
   <property name="label" type="string" value="open_doorway_5"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="55" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_dark_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="56" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_dark_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="57" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_dark_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="58" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_dark_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="59" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_light_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="60" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="cobble_light_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="61" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_61"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="62" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="brick_wall_62"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="63" type="pillar">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="stone_pillar_63"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="64" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="barrel_closed_a"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="65" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="barrel_closed_b"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="66" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_66"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="67" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_67"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="68" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_68"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="69" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_69"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="70" type="wall_rim">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_rim_70"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="71" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="wood_wall_0"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="72" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="wood_wall_1"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="73" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="grated_wall_0"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="74" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="grated_wall_1"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="75" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="spiked_arch_0"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="76" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="spiked_arch_1"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="77" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="dirt_wavy_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="79" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="dirt_smooth_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="81" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="stone_cracked_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="83" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_83"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="84" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="brick_wall_84"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="85" type="pillar">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="stone_pillar_85"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="86" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="barrel_grated_a"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="87" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="barrel_grated_b"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="88" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_top_88"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="89" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_top_89"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="90" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_top_90"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="91" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_top_91"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="92" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_top_92"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="93" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="wood_wall_2"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="94" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="wood_wall_3"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="95" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="grated_wall_2"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="96" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="grated_wall_3"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="97" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="spiked_arch_2"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="98" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="spiked_arch_3"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="99" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_wavy_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="100" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_wavy_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="101" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_smooth_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="102" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_smooth_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="103" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="stone_cracked_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="104" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="stone_cracked_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="105" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_105"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="106" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_106"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="107" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_recess_107"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="108" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="barricade_a"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="109" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="barricade_b"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="110" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_mid_110"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="111" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_mid_111"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="112" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_mid_112"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="113" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_mid_113"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="114" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_mid_114"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="115" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="wood_wall_4"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="116" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="wood_wall_5"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="117" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="grated_wall_4"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="118" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="grated_wall_5"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="119" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="spiked_arch_4"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="120" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="spiked_arch_5"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="121" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_wavy_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="122" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_wavy_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="123" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_smooth_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="124" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="dirt_smooth_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="125" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="stone_cracked_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="126" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="stone_cracked_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="127" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_127"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="128" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_128"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="129" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_recess_129"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="130" type="platform_top">
  <properties>
   <property name="category" type="string" value="platform"/>
   <property name="label" type="string" value="stone_block_top_130"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="131" type="platform_top">
  <properties>
   <property name="category" type="string" value="platform"/>
   <property name="label" type="string" value="stone_block_top_131"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="132" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_bl"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="133" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_base_133"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="134" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_base_134"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="135" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_base_135"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="136" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_br"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="137" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="iron_gate_0"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="138" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="iron_gate_1"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="139" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="barred_arch_0"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="140" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="barred_arch_1"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="141" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_arch_0"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="142" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_arch_1"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="2"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="143" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="sand_gravel_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="145" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="soil_dark_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="147" type="floor">
  <properties>
   <property name="category" type="string" value="floor"/>
   <property name="label" type="string" value="flagstone_full"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="149" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_149"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="150" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_150"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="151" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_recess_151"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="152" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="stone_block_front_152"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="153" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="stone_block_front_153"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="155" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_bl"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="156" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="cliff_face_base_156"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="157" type="wall_bevel">
  <properties>
   <property name="category" type="string" value="wall_bevel"/>
   <property name="label" type="string" value="cliff_bevel_br"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="159" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="iron_gate_2"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="160" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="iron_gate_3"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="161" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="barred_arch_2"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="162" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="barred_arch_3"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="163" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_arch_2"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="164" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_arch_3"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="165" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="sand_gravel_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="166" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="sand_gravel_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="167" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="soil_dark_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="168" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="soil_dark_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="169" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="flagstone_bevel_tl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tl"/>
  </properties>
 </tile>
 <tile id="170" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="flagstone_bevel_tr"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="tr"/>
  </properties>
 </tile>
 <tile id="171" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="rock_wall_171"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="172" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="skull_bones"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="173" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="ribcage"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="174" type="platform_top">
  <properties>
   <property name="category" type="string" value="platform"/>
   <property name="label" type="string" value="earth_block_top_174"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="175" type="platform_top">
  <properties>
   <property name="category" type="string" value="platform"/>
   <property name="label" type="string" value="earth_block_top_175"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="1"/>
  </properties>
 </tile>
 <tile id="176" type="meta">
  <properties>
   <property name="category" type="string" value="meta"/>
   <property name="label" type="string" value="label_text"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="177" type="meta">
  <properties>
   <property name="category" type="string" value="meta"/>
   <property name="label" type="string" value="label_text"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="178" type="meta">
  <properties>
   <property name="category" type="string" value="meta"/>
   <property name="label" type="string" value="label_text"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="179" type="meta">
  <properties>
   <property name="category" type="string" value="meta"/>
   <property name="label" type="string" value="label_text"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="180" type="meta">
  <properties>
   <property name="category" type="string" value="meta"/>
   <property name="label" type="string" value="label_text"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="181" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="iron_gate_4"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="182" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="iron_gate_5"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="183" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="barred_arch_4"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="184" type="gate">
  <properties>
   <property name="category" type="string" value="gate"/>
   <property name="label" type="string" value="barred_arch_5"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="185" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_arch_4"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="186" type="arch">
  <properties>
   <property name="category" type="string" value="arch"/>
   <property name="label" type="string" value="cave_arch_5"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="height_tiles" type="int" value="3"/>
  </properties>
 </tile>
 <tile id="187" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="sand_gravel_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="188" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="sand_gravel_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="189" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="soil_dark_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="190" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="soil_dark_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="191" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="flagstone_bevel_bl"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="bl"/>
  </properties>
 </tile>
 <tile id="192" type="floor_bevel">
  <properties>
   <property name="category" type="string" value="floor_bevel"/>
   <property name="label" type="string" value="flagstone_bevel_br"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
   <property name="bevel" type="string" value="br"/>
  </properties>
 </tile>
 <tile id="193" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="stalagmite"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="194" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="crossed_bones"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="195" type="prop">
  <properties>
   <property name="category" type="string" value="prop"/>
   <property name="label" type="string" value="pelvis_bones"/>
   <property name="passable" type="bool" value="true"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="196" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="earth_block_front_196"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <tile id="197" type="wall">
  <properties>
   <property name="category" type="string" value="wall"/>
   <property name="label" type="string" value="earth_block_front_197"/>
   <property name="passable" type="bool" value="false"/>
   <property name="elevation" type="int" value="0"/>
  </properties>
 </tile>
 <wangsets>
  <wangset name="Cave Floors (45° Bevel)" type="corner" tile="11">
   <wangcolor name="Cobble Dark" color="#6b4c39" tile="11" probability="1"/>
   <wangcolor name="Dirt Dark" color="#402920" tile="13" probability="1"/>
   <wangcolor name="Cobble Light" color="#875e48" tile="15" probability="1"/>
   <wangcolor name="Dirt Wavy" color="#5c4030" tile="77" probability="1"/>
   <wangcolor name="Dirt Smooth" color="#4a3126" tile="79" probability="1"/>
   <wangcolor name="Stone Cracked" color="#6e4d3b" tile="81" probability="1"/>
   <wangcolor name="Sand Gravel" color="#75543f" tile="143" probability="1"/>
   <wangcolor name="Soil Dark" color="#452d22" tile="145" probability="1"/>
   <wangcolor name="Flagstone" color="#664838" tile="147" probability="1"/>
   <wangtile tileid="11" wangid="0,1,0,1,0,1,0,1"/>
   <wangtile tileid="13" wangid="0,2,0,2,0,2,0,2"/>
   <wangtile tileid="15" wangid="0,3,0,3,0,3,0,3"/>
   <wangtile tileid="33" wangid="0,0,0,1,0,0,0,0"/>
   <wangtile tileid="34" wangid="0,0,0,0,0,1,0,0"/>
   <wangtile tileid="35" wangid="0,0,0,2,0,0,0,0"/>
   <wangtile tileid="36" wangid="0,0,0,0,0,2,0,0"/>
   <wangtile tileid="37" wangid="0,0,0,3,0,0,0,0"/>
   <wangtile tileid="38" wangid="0,0,0,0,0,3,0,0"/>
   <wangtile tileid="55" wangid="0,1,0,0,0,0,0,0"/>
   <wangtile tileid="56" wangid="0,0,0,0,0,0,0,1"/>
   <wangtile tileid="57" wangid="0,2,0,0,0,0,0,0"/>
   <wangtile tileid="58" wangid="0,0,0,0,0,0,0,2"/>
   <wangtile tileid="59" wangid="0,3,0,0,0,0,0,0"/>
   <wangtile tileid="60" wangid="0,0,0,0,0,0,0,3"/>
   <wangtile tileid="77" wangid="0,4,0,4,0,4,0,4"/>
   <wangtile tileid="79" wangid="0,5,0,5,0,5,0,5"/>
   <wangtile tileid="81" wangid="0,6,0,6,0,6,0,6"/>
   <wangtile tileid="99" wangid="0,0,0,4,0,0,0,0"/>
   <wangtile tileid="100" wangid="0,0,0,0,0,4,0,0"/>
   <wangtile tileid="101" wangid="0,0,0,5,0,0,0,0"/>
   <wangtile tileid="102" wangid="0,0,0,0,0,5,0,0"/>
   <wangtile tileid="103" wangid="0,0,0,6,0,0,0,0"/>
   <wangtile tileid="104" wangid="0,0,0,0,0,6,0,0"/>
   <wangtile tileid="121" wangid="0,4,0,0,0,0,0,0"/>
   <wangtile tileid="122" wangid="0,0,0,0,0,0,0,4"/>
   <wangtile tileid="123" wangid="0,5,0,0,0,0,0,0"/>
   <wangtile tileid="124" wangid="0,0,0,0,0,0,0,5"/>
   <wangtile tileid="125" wangid="0,6,0,0,0,0,0,0"/>
   <wangtile tileid="126" wangid="0,0,0,0,0,0,0,6"/>
   <wangtile tileid="143" wangid="0,7,0,7,0,7,0,7"/>
   <wangtile tileid="145" wangid="0,8,0,8,0,8,0,8"/>
   <wangtile tileid="147" wangid="0,9,0,9,0,9,0,9"/>
   <wangtile tileid="165" wangid="0,0,0,7,0,0,0,0"/>
   <wangtile tileid="166" wangid="0,0,0,0,0,7,0,0"/>
   <wangtile tileid="167" wangid="0,0,0,8,0,0,0,0"/>
   <wangtile tileid="168" wangid="0,0,0,0,0,8,0,0"/>
   <wangtile tileid="169" wangid="0,0,0,9,0,0,0,0"/>
   <wangtile tileid="170" wangid="0,0,0,0,0,9,0,0"/>
   <wangtile tileid="187" wangid="0,7,0,0,0,0,0,0"/>
   <wangtile tileid="188" wangid="0,0,0,0,0,0,0,7"/>
   <wangtile tileid="189" wangid="0,8,0,0,0,0,0,0"/>
   <wangtile tileid="190" wangid="0,0,0,0,0,0,0,8"/>
   <wangtile tileid="191" wangid="0,9,0,0,0,0,0,0"/>
   <wangtile tileid="192" wangid="0,0,0,0,0,0,0,9"/>
  </wangset>
  <wangset name="Cave Cliff &amp; Chasm" type="corner" tile="90">
   <wangcolor name="Cliff Wall" color="#593e2e" tile="90" probability="1"/>
   <wangcolor name="Chasm Void" color="#140e0b" tile="46" probability="1"/>
   <wangtile tileid="1" wangid="0,0,0,1,0,0,0,0"/>
   <wangtile tileid="4" wangid="0,0,0,0,0,1,0,0"/>
   <wangtile tileid="46" wangid="0,2,0,2,0,2,0,2"/>
   <wangtile tileid="89" wangid="0,1,0,1,0,1,0,1"/>
   <wangtile tileid="90" wangid="0,1,0,1,0,1,0,1"/>
   <wangtile tileid="91" wangid="0,1,0,1,0,1,0,1"/>
   <wangtile tileid="111" wangid="0,1,0,1,0,1,0,1"/>
   <wangtile tileid="112" wangid="0,1,0,1,0,1,0,1"/>
   <wangtile tileid="113" wangid="0,1,0,1,0,1,0,1"/>
   <wangtile tileid="132" wangid="0,1,0,0,0,0,0,0"/>
   <wangtile tileid="136" wangid="0,0,0,0,0,0,0,1"/>
  </wangset>
 </wangsets>
</tileset>
