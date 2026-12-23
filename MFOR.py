# Source Generated with Decompyle++
# File: MFOR.pyc (Python 3.8)

import argparse
import random
import sys
import zlib
from datetime import datetime
from pathlib import Path
version = '2024.02.10'

def main():
    parser = argparse.ArgumentParser(f'''Metroid Fusion Open Randomizer v{version}''', **('description',))
    parser.add_argument('-file', 'Path to unmodified game (Metroid Fusion (U).gba)', **('help',))
    parser.add_argument('-seed', None, 'Optional seed value', **('default', 'help'))
    parser.add_argument('-difficulty', [
        '0',
        '1',
        '2',
        '3',
        '4',
        '5',
        'r'], '0', 'Trick difficulty level 0-5 (default 0)', **('choices', 'default', 'help'))
    parser.add_argument('-race', [
        't',
        'f',
        'r'], 'f', 'Generate race seed (no spoiler log)', **('choices', 'default', 'help'))
    parser.add_argument('-hidden', [
        't',
        'f',
        'r'], 'f', 'All items use ? tank graphics', **('choices', 'default', 'help'))
    parser.add_argument('-limit', [
        't',
        'f',
        'r'], 'f', 'Major/minor item pool', **('choices', 'default', 'help'))
    parser.add_argument('-missiles', [
        't',
        'f',
        'r'], 'f', 'Missile upgrades enable the Missile launcher (default f)', **('choices', 'default', 'help'))
    parser.add_argument('-bombs', [
        't',
        'f',
        'r'], 'f', 'Enable Power Bombs without normal Bombs (default f)', **('choices', 'default', 'help'))
    parser.add_argument('-hazards', [
        't',
        'f',
        'r'], 'f', 'Logic allows hazard runs (default f)', **('choices', 'default', 'help'))
    parser.add_argument('-security', [
        't',
        'f',
        'r'], 'f', 'Split security: if split, security stations only unlock their specific security level.By default, higher level security stations will unlock all lesser security levels.', **('choices', 'default', 'help'))
    parser.add_argument('-sectors', [
        't',
        'f',
        'r'], 'f', 'Choose whether to shuffle the arrangement of the Sectors', **('choices', 'default', 'help'))
    parser.add_argument('-tubes', [
        't',
        'f',
        'r'], 'f', 'Choose whether to shuffle the tube connections between the Sectors', **('choices', 'default', 'help'))
    parser.add_argument('-palettes', 'Enable palette shuffle: [t]ilesets, [b]eams, [s]uits, s[p]rites', **('help',))
    parser.add_argument('-num', 1, 'Number of seeds to generate', **('default', 'help'))
    parser.add_argument('-patch', False, 'store_true', 'Generate BPS patch for easy sharing', **('default', 'action', 'help'))
    args = parser.parse_args()
    if not hasattr(args, 'debug'):
        args.debug = False
    if args.file:
        start_randomizer = start_randomizer
        import Randomizer
        settings = dict()
        logic = list()
        settings.update({
            '-SEED-': args.seed })
        if args.difficulty == 'r':
            args.difficulty = random.randrange(6)
            logic.append(f'''Difficulty: {args.difficulty}''')
        else:
            args.difficulty = int(args.difficulty)
        if args.race == 'r':
            args.race = random.choice([
                True,
                False])
            logic.append(f'''Race: {args.race}''')
        elif args.race == 't':
            args.race = True
        else:
            args.race = False
        if args.hidden == 'r':
            args.hidden = random.choice([
                True,
                False])
            logic.append(f'''Hide items: {args.hidden}''')
        elif args.hidden == 't':
            args.hidden = True
        else:
            args.hidden = False
        if args.limit == 'r':
            args.limit = random.choice([
                True,
                False])
            logic.append(f'''Major/minor: {args.limit}''')
        elif args.limit == 't':
            args.limit = True
        else:
            args.limit = False
        if args.missiles == 'r':
            args.missiles = random.choice([
                True,
                False])
            logic.append(f'''Missile launcher: {'any' if args.missiles else 'main'}''')
        elif args.missiles == 't':
            args.missiles = True
        else:
            args.missiles = False
        if args.bombs == 'r':
            args.bombs = random.choice([
                True,
                False])
            logic.append(f'''Power Bombs require: {'data' if args.bombs else 'bombs'}''')
        elif args.bombs == 't':
            args.bombs = True
        else:
            args.bombs = False
        if args.hazards == 'r':
            args.hazards = random.choice([
                True,
                False])
            logic.append(f'''Hazard runs: {args.hazards}''')
        elif args.hazards == 't':
            args.hazards = True
        else:
            args.hazards = False
        if args.security == 'r':
            args.security = random.choice([
                True,
                False])
            logic.append(f'''Split security: {args.security}''')
        elif args.security == 't':
            args.security = True
        else:
            args.security = False
        if args.sectors == 'r':
            args.sectors = random.choice([
                True,
                False])
            logic.append(f'''Shuffle Sectors: {args.sectors}''')
        elif args.sectors == 't':
            args.sectors = True
        else:
            args.sectors = False
        if args.tubes == 'r':
            args.tubes = random.choice([
                True,
                False])
            logic.append(f'''Shuffle tubes: {args.tubes}''')
        elif args.tubes == 't':
            args.tubes = True
        else:
            args.tubes = False
        settings.update({
            '-DIFFICULTY-': args.difficulty })
        settings.update({
            '-RACE-': args.race })
        settings.update({
            '-HIDEITEMS-': args.hidden })
        settings.update({
            '-MAJORMINOR-': args.limit })
        settings.update({
            '-MISSILEDATA-': args.missiles })
        settings.update({
            '-PBDATA-': args.bombs })
        settings.update({
            '-HAZARDRUNS-': args.hazards })
        settings.update({
            '-SPLITSECURITY-': args.security })
        settings.update({
            '-SHUFFLESECTORS-': args.sectors })
        settings.update({
            '-SHUFFLETUBES-': args.tubes })
        if args.num:
            args.num = int(args.num)
            if args.num < 1:
                args.num = 1
            settings.update({
                '-NUM-': args.num })
        else:
            settings.update({
                '-NUM-': 1 })
        settings.update({
            '-PATCH-': args.patch })
        settings.update({
            'Debug': args.debug })
        settings.update({
            '-PALTILESETS-': False })
        settings.update({
            '-PALSPRITES-': False })
        settings.update({
            '-PALSUITS-': False })
        settings.update({
            '-PALBEAMS-': False })
        if args.palettes:
            if 't' in args.palettes:
                settings.update({
                    '-PALTILESETS-': True })
            if 'b' in args.palettes:
                settings.update({
                    '-PALBEAMS-': True })
            if 's' in args.palettes:
                settings.update({
                    '-PALSUITS-': True })
            if 'p' in args.palettes:
                settings.update({
                    '-PALSPRITES-': True })
        settings = (lambda .0 = None: pass# WARNING: Decompyle incomplete
)(sorted(settings.keys()))
        start_randomizer(args.file, settings)
        if len(logic) > 0:
            print('\nRandom settings:')
        for item in logic:
            print(item)
    else:
        import GUI
        GUI.main_window(args.debug)


def _init():
    checksum = file_hash(Path(__file__).parent / 'data' / 'MFOR.bps')
    if checksum != 558161692:
        sys.exit('Error: Core files could not be read. Please go to https://metroidconstruction.com/ and re-download MFOR.')
    Path(Path.cwd() / 'seeds').mkdir(True, **('exist_ok',))
    Path(Path.cwd() / 'spoilers').mkdir(True, **('exist_ok',))


def file_hash(file_name, checksum = (0,)):
    
    try:
        file = bytearray(Path(file_name).read_bytes())
        checksum = zlib.crc32(file, checksum)
    finally:
        pass
    except FileNotFoundError:
        sys.exit(f'''Error: {file_name} could not be opened.''')
    

    return checksum & 0xFFFFFFFF

if __name__ == '__main__':
    _init()
    main()
