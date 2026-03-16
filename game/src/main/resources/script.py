import os

def rename_assets(dry_run=True):
    # Mapping folders to their primary category and sub-category
    # Format: folder_name: (category, entity_name)
    folder_configs = {
        "enemies": ("entity", "farmer_enemy"),
        "farmer": ("entity", "farmer"),
        "pigMC": ("entity", "pig_mc"),
        "playerPig": ("entity", "pig_player"),
        "object": ("object", ""),
        "houses": ("structure", ""),
        "ingameStats": ("ui", ""),
        "tiles": ("tile", "environment"),
        "fence": ("tile", "fence"),
        "plants": ("tile", "plant"),
        "traps": ("trap", ""),
        "sounds": ("sfx", "")
    }

    # Strict direction mapping
    dir_map = {
        "up": "up", 
        "back": "up",
        "down": "down", 
        "front": "down", 
        "forward": "down",
        "left": "left",
        "right": "right"
    }

    print(f"{'--- DRY RUN ACTIVE: No files will be changed ---' if dry_run else '--- EXECUTING RENAMES ---'}")

    for folder, (cat, sub) in folder_configs.items():
        if not os.path.exists(folder):
            continue

        for filename in os.listdir(folder):
            # Skip hidden files
            if filename.startswith(".") or os.path.isdir(os.path.join(folder, filename)):
                continue

            old_path = os.path.join(folder, filename)
            name_part, ext = os.path.splitext(filename.lower())
            
            # Clean up artifacts like "copy" or extra spaces
            name_part = name_part.replace("copy", "").strip()
            
            new_name = ""

            # 1. Handle Entity Folders (Characters/Enemies)
            if cat == "entity":
                found_dir = "none"
                for key, val in dir_map.items():
                    if key in name_part:
                        found_dir = val
                        break
                
                # Extract index number
                index = "".join(filter(str.isdigit, name_part))
                index_str = f"_{index.zfill(2)}" if index else "_01"
                
                new_name = f"{cat}_{sub}_walk_{found_dir}{index_str}{ext}"

            # 2. Handle Tiles (Environment, Fence, Plants)
            elif cat == "tile":
                index = "".join(filter(str.isdigit, name_part))
                index_str = f"_{index.zfill(2)}" if index else ""
                
                # If it's a generic "tile000" name, use the sub-category label
                label = sub if "tile" in name_part else name_part
                new_name = f"{cat}_{label}{index_str}{ext}"

            # 3. Handle UI, Objects, and Traps
            elif cat in ["ui", "object", "trap", "sfx"]:
                # Custom mapping for your specific game logic
                special_cases = {
                    "capturedpig": "pig_captured",
                    "noncapturedpig": "pig_empty",
                    "heart": "heart_full",
                    "lostheart": "heart_empty",
                    "efence": "electric_fence",
                    "rescuepig": "pig_rescue",
                    "bgmusic": "background_music"
                }
                label = special_cases.get(name_part, name_part)
                new_name = f"{cat}_{label}{ext}"

            # 4. Fallback for structures or unspecified
            else:
                new_name = f"{cat}_{name_part}{ext}"

            new_path = os.path.join(folder, new_name)

            if old_path != new_path:
                print(f"Proposed: {folder}/{filename}  -->  {new_name}")
                if not dry_run:
                    os.rename(old_path, new_path)

if __name__ == "__main__":
    # Change to False to apply changes
    rename_assets(dry_run=False)
