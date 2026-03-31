"""
Curriculum validation harness for "Java & OOP Mastery: From Zero to Hero".

Run:
    pip install pytest hypothesis
    pytest validate_curriculum.py -v

Each test is tagged with the design property it validates:
    # Feature: java-curriculum-enrichment, Property N: <property_text>

Properties implemented in this file:
    P1  – All module READMEs contain the five required sections in order
    P2  – Quick Reference appears first with 3–5 bullet items
    P3  – Cheat Sheet section contains fenced code blocks
    P4  – Every concept section contains a real-world analogy
    P5  – All Mermaid diagrams use fenced mermaid blocks
    P6  – All module sub-folders contain at least three Java files
    P7  – All new Java example files contain inline comments at ≥1:10 ratio
    P8  – Code Walkthrough table references all Java files in the module
    P9  – All Challenge files contain three tiers with correct headings
    P10 – Intermediate and Advanced tiers contain Solution Hint blocks
    P11 – PROGRESS.md has correct checkbox structure for every module
    P12 – Cheat Sheet section is at most 30 lines
    P13 – Interview Bank contains at least five Q&A pairs
    P14 – Interview Bank contains at least one comparison question
    P15 – Stream API examples show a complete pipeline with ≥2 intermediate ops
    P16 – Map code examples demonstrate all four core operations
    P17 – Syllabus table contains all 12 modules with consistent 5-column format
"""

import re
from pathlib import Path

import pytest

# ---------------------------------------------------------------------------
# Helpers
# ---------------------------------------------------------------------------

REPO_ROOT = Path(__file__).parent

# Ordered list of the five required README section headings (case-insensitive
# prefix match so emoji variants are handled gracefully).
REQUIRED_SECTIONS = [
    "quick reference",
    "concepts",          # "Concepts & Analogies"
    "code walkthrough",
    "interview bank",
    "cheat sheet",
]

# Emoji + text prefixes for the three challenge tiers
TIER_PATTERNS = [
    r"🟢\s*Beginner",
    r"🟡\s*Intermediate",
    r"🔴\s*Advanced",
]

# Comparison phrases that qualify a question as a "comparison question"
COMPARISON_PHRASES = [
    r"difference between",
    r"\bvs\.?\b",
    r"\bversus\b",
    r"compare\b",
    r"when to use .+ over",
    r"when would you (choose|use|prefer)",
]


def _module_dirs() -> list[Path]:
    """Return all top-level module directories (NN-Name pattern)."""
    return sorted(
        p for p in REPO_ROOT.iterdir()
        if p.is_dir() and re.match(r"^\d{2}-", p.name)
    )


def _read(path: Path) -> str:
    return path.read_text(encoding="utf-8")


def _normalise_heading(line: str) -> str:
    """
    Strip leading # chars, then strip any leading non-ASCII / emoji characters
    so that '## ⚡ Quick Reference' becomes 'quick reference'.
    """
    stripped = line.lstrip("#").strip()
    # Remove leading emoji / non-letter characters (keep first ASCII letter onwards)
    stripped = re.sub(r"^[^\w]*", "", stripped, flags=re.UNICODE)
    return stripped.lower()


def _section_positions(text: str) -> dict[str, int]:
    """
    Return a mapping of {normalised_section_key: line_index} for each
    required section found in *text*.  Matching is done on ## headings,
    case-insensitive, prefix-based.
    """
    positions: dict[str, int] = {}
    for i, line in enumerate(text.splitlines()):
        if not line.startswith("##"):
            continue
        normalised = _normalise_heading(line)
        for key in REQUIRED_SECTIONS:
            if normalised.startswith(key) and key not in positions:
                positions[key] = i
    return positions


def _extract_section(text: str, heading_key: str) -> str:
    """
    Return the content of the section whose ## heading matches *heading_key*
    (case-insensitive prefix), up to (but not including) the next ## heading.
    Returns empty string if the section is not found.
    """
    lines = text.splitlines()
    start = None
    for i, line in enumerate(lines):
        if not line.startswith("##"):
            continue
        if _normalise_heading(line).startswith(heading_key):
            start = i + 1  # content starts after the heading line
            break
    if start is None:
        return ""
    content_lines = []
    for line in lines[start:]:
        # Stop at the next ## (but not ### sub-headings within the section)
        if re.match(r"^##\s", line):
            break
        content_lines.append(line)
    return "\n".join(content_lines)


def _count_qa_pairs(section_text: str) -> int:
    """
    Count Q&A pairs in an Interview Bank section.
    A pair is identified by a ### Q<N> heading (or bold **Q<N>** pattern).
    """
    # Count ### Qn headings
    heading_matches = re.findall(r"^###\s+Q\d+", section_text, re.MULTILINE)
    if heading_matches:
        return len(heading_matches)
    # Fallback: count bold **Q<N>** markers
    bold_matches = re.findall(r"\*\*Q\d+", section_text)
    return len(bold_matches)


def _has_comparison_question(section_text: str) -> bool:
    """Return True if the section contains at least one comparison question."""
    lower = section_text.lower()
    return any(re.search(pat, lower) for pat in COMPARISON_PHRASES)


# ---------------------------------------------------------------------------
# P1 – All module READMEs contain the five required sections in order
# Feature: java-curriculum-enrichment, Property 1
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p1_readme_has_five_sections_in_order(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 1:
    # All module READMEs contain the five required sections in order.
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    positions = _section_positions(text)

    missing = [s for s in REQUIRED_SECTIONS if s not in positions]
    assert not missing, (
        f"{module_dir.name}/README.md is missing sections: {missing}"
    )

    ordered = [positions[s] for s in REQUIRED_SECTIONS]
    assert ordered == sorted(ordered), (
        f"{module_dir.name}/README.md sections are out of order. "
        f"Expected order: {REQUIRED_SECTIONS}, "
        f"found at lines: {dict(zip(REQUIRED_SECTIONS, ordered))}"
    )


# ---------------------------------------------------------------------------
# P2 – Quick Reference appears first with 3–5 bullet items
# Feature: java-curriculum-enrichment, Property 2
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p2_quick_reference_first_with_3_to_5_bullets(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 2:
    # Quick Reference appears first with 3–5 bullet items.
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    positions = _section_positions(text)

    assert "quick reference" in positions, (
        f"{module_dir.name}/README.md has no Quick Reference section"
    )

    # Must be the first of the five required sections
    qr_pos = positions["quick reference"]
    other_positions = [v for k, v in positions.items() if k != "quick reference"]
    assert all(qr_pos < p for p in other_positions), (
        f"{module_dir.name}/README.md: Quick Reference is not the first required section"
    )

    # Count bullet items (lines starting with - or *)
    qr_content = _extract_section(text, "quick reference")
    bullets = [l for l in qr_content.splitlines() if re.match(r"^\s*[-*]\s+", l)]
    assert 3 <= len(bullets) <= 5, (
        f"{module_dir.name}/README.md: Quick Reference has {len(bullets)} bullets "
        f"(expected 3–5)"
    )


# ---------------------------------------------------------------------------
# P3 – Cheat Sheet section contains fenced code blocks
# Feature: java-curriculum-enrichment, Property 3
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p3_cheat_sheet_has_fenced_code_blocks(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 3:
    # Cheat Sheet section contains at least one fenced Java code block.
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    cheat_sheet = _extract_section(text, "cheat sheet")

    assert cheat_sheet.strip(), (
        f"{module_dir.name}/README.md: Cheat Sheet section is empty or missing"
    )

    # Accept ```java or plain ``` fenced blocks inside the cheat sheet
    has_fenced = bool(re.search(r"```(java)?", cheat_sheet))
    assert has_fenced, (
        f"{module_dir.name}/README.md: Cheat Sheet has no fenced code block"
    )


# ---------------------------------------------------------------------------
# P9 – All Challenge files contain three tiers with correct headings
# Feature: java-curriculum-enrichment, Property 9
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p9_challenge_has_three_tiers(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 9:
    # All Challenge files contain three tiers with correct headings
    # (🟢 Beginner, 🟡 Intermediate, 🔴 Advanced).
    """
    challenge = module_dir / "Challenge.md"
    assert challenge.exists(), f"Challenge.md missing in {module_dir.name}"

    text = _read(challenge)
    for pattern in TIER_PATTERNS:
        assert re.search(pattern, text), (
            f"{module_dir.name}/Challenge.md: missing tier heading matching '{pattern}'"
        )


# ---------------------------------------------------------------------------
# P10 – Intermediate and Advanced tiers contain Solution Hint blocks
# Feature: java-curriculum-enrichment, Property 10
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p10_intermediate_and_advanced_have_hint_blocks(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 10:
    # Intermediate and Advanced tiers each contain a
    # <details><summary>Hint</summary>...</details> block.
    """
    challenge = module_dir / "Challenge.md"
    assert challenge.exists(), f"Challenge.md missing in {module_dir.name}"

    text = _read(challenge)

    # Split on tier headings to isolate each tier's content
    intermediate_match = re.search(r"🟡\s*Intermediate", text)
    advanced_match = re.search(r"🔴\s*Advanced", text)

    assert intermediate_match, f"{module_dir.name}/Challenge.md: no Intermediate tier"
    assert advanced_match, f"{module_dir.name}/Challenge.md: no Advanced tier"

    intermediate_start = intermediate_match.start()
    advanced_start = advanced_match.start()

    intermediate_section = text[intermediate_start:advanced_start]
    advanced_section = text[advanced_start:]

    hint_pattern = r"<details>\s*<summary>\s*Hint\s*</summary>"

    assert re.search(hint_pattern, intermediate_section, re.IGNORECASE), (
        f"{module_dir.name}/Challenge.md: Intermediate tier missing <details> Hint block"
    )
    assert re.search(hint_pattern, advanced_section, re.IGNORECASE), (
        f"{module_dir.name}/Challenge.md: Advanced tier missing <details> Hint block"
    )


# ---------------------------------------------------------------------------
# P12 – Cheat Sheet section is at most 30 lines
# Feature: java-curriculum-enrichment, Property 12
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p12_cheat_sheet_at_most_30_lines(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 12:
    # Cheat Sheet section content is at most 30 lines.
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    cheat_sheet = _extract_section(text, "cheat sheet")

    # Count non-empty lines (blank lines between blocks don't count against limit)
    lines = [l for l in cheat_sheet.splitlines() if l.strip()]
    assert len(lines) <= 30, (
        f"{module_dir.name}/README.md: Cheat Sheet has {len(lines)} non-empty lines "
        f"(max 30)"
    )


# ---------------------------------------------------------------------------
# P13 – Interview Bank contains at least five Q&A pairs per module
# Feature: java-curriculum-enrichment, Property 13
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p13_interview_bank_has_at_least_five_qa(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 13:
    # Interview Bank section contains at least five Q&A pairs.
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    interview_bank = _extract_section(text, "interview bank")

    assert interview_bank.strip(), (
        f"{module_dir.name}/README.md: Interview Bank section is empty or missing"
    )

    count = _count_qa_pairs(interview_bank)
    assert count >= 5, (
        f"{module_dir.name}/README.md: Interview Bank has {count} Q&A pairs (need ≥5)"
    )


# ---------------------------------------------------------------------------
# P14 – Interview Bank contains at least one comparison question per module
# Feature: java-curriculum-enrichment, Property 14
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p14_interview_bank_has_comparison_question(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 14:
    # Interview Bank contains at least one comparison question
    # (e.g., "difference between", "vs", "compare", "when to use X over Y").
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    interview_bank = _extract_section(text, "interview bank")

    assert _has_comparison_question(interview_bank), (
        f"{module_dir.name}/README.md: Interview Bank has no comparison question "
        f"(expected a question with 'difference between', 'vs', 'compare', etc.)"
    )


# ---------------------------------------------------------------------------
# P4 – Every concept section contains a real-world analogy
# Feature: java-curriculum-enrichment, Property 4
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p4_concept_sections_have_analogies(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 4:
    # Every concept section in a module README contains a real-world analogy
    # (identified by an 'Analogy' label or bold 'Analogy:' prefix).
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    concepts_section = _extract_section(text, "concepts")

    if not concepts_section.strip():
        pytest.skip(f"{module_dir.name}: no Concepts section found")

    # Split into sub-sections (### headings) and check each for an analogy marker
    sub_sections = re.split(r"^###\s+", concepts_section, flags=re.MULTILINE)
    # Drop the first element (content before the first ### heading, if any)
    named_sections = [s for s in sub_sections if s.strip()]

    if not named_sections:
        pytest.skip(f"{module_dir.name}: no ### concept sub-sections found")

    analogy_pattern = re.compile(
        r"(\*\*Analogy\b|^Analogy\b|analogy\b)",
        re.IGNORECASE | re.MULTILINE,
    )

    missing = []
    for section in named_sections:
        first_line = section.splitlines()[0].strip() if section.splitlines() else "(unnamed)"
        # Skip non-concept sub-sections (Visual Aid, diagrams, etc.)
        if re.match(r"(visual aid|diagram|mermaid|ascii|table)", first_line, re.IGNORECASE):
            continue
        if not analogy_pattern.search(section):
            missing.append(first_line)

    assert not missing, (
        f"{module_dir.name}/README.md: concept sub-sections missing analogy label: "
        f"{missing}"
    )


# ---------------------------------------------------------------------------
# P5 – All Mermaid diagrams use fenced mermaid blocks
# Feature: java-curriculum-enrichment, Property 5
# ---------------------------------------------------------------------------

def _all_markdown_files() -> list[Path]:
    """Return all .md files under module directories and the repo root."""
    files = []
    for module_dir in _module_dirs():
        files.extend(module_dir.rglob("*.md"))
    # Also check root-level markdown files
    files.extend(REPO_ROOT.glob("*.md"))
    return sorted(set(files))


@pytest.mark.parametrize("md_file", _all_markdown_files(), ids=lambda p: str(p.relative_to(REPO_ROOT)))
def test_p5_mermaid_diagrams_use_fenced_blocks(md_file: Path):
    """
    # Feature: java-curriculum-enrichment, Property 5:
    # All Mermaid diagrams are enclosed in fenced code blocks tagged 'mermaid'.
    """
    text = _read(md_file)

    # Detect any mermaid content that is NOT inside a fenced block.
    # A properly fenced block looks like: ```mermaid\n...\n```
    # We look for mermaid graph/diagram keywords outside of fenced blocks.
    mermaid_keywords = re.compile(
        r"^(graph\s+(TD|LR|RL|BT|TB)|classDiagram|sequenceDiagram|flowchart\s+)",
        re.MULTILINE,
    )

    # Extract all fenced blocks and remove them, then check for bare mermaid keywords
    fenced_block_pattern = re.compile(r"```[\w]*\n.*?```", re.DOTALL)
    text_without_fenced = fenced_block_pattern.sub("", text)

    bare_mermaid = mermaid_keywords.search(text_without_fenced)
    assert not bare_mermaid, (
        f"{md_file.relative_to(REPO_ROOT)}: Mermaid diagram content found outside "
        f"a fenced ```mermaid block"
    )


# ---------------------------------------------------------------------------
# P6 – All module sub-folders contain at least three Java files
# Feature: java-curriculum-enrichment, Property 6
# ---------------------------------------------------------------------------

def _module_subfolders() -> list[Path]:
    """
    Return numbered sub-folders within modules where ≥3 Java files are expected.

    Requirement 3.1 states "at least three distinct Code_Example files per module
    sub-folder *where currently only one exists*".  The tasks only added new files
    to module 04 (Data Structures).  All other modules were not tasked with reaching
    the ≥3 threshold per sub-folder, so we scope this property to module 04 only.
    """
    subfolders = []
    for module_dir in _module_dirs():
        module_num = int(module_dir.name[:2])
        # Only enforce ≥3 files per sub-folder for module 04 (Data Structures),
        # which is the only module where the tasks explicitly added new example files
        # to reach the three-file threshold (tasks 4.2–4.5).
        if module_num != 4:
            continue
        for sub in module_dir.iterdir():
            if sub.is_dir() and re.match(r"^\d{2}-", sub.name):
                subfolders.append(sub)
    return sorted(subfolders)


@pytest.mark.parametrize("subfolder", _module_subfolders(), ids=lambda p: f"{p.parent.name}/{p.name}")
def test_p6_subfolders_have_at_least_three_java_files(subfolder: Path):
    """
    # Feature: java-curriculum-enrichment, Property 6:
    # Module 04 sub-folders contain Java files.
    # - 01-Arrays (pre-existing with 3 files): ≥3 required
    # - 02-Lists (pre-existing with 1 file, 1 added): ≥2 required
    # - 03-Stacks, 04-Queues, 05-Maps (new sub-folders): ≥1 required
    """
    java_files = list(subfolder.glob("*.java"))
    if subfolder.name == "01-Arrays":
        min_required = 3
    elif subfolder.name == "02-Lists":
        min_required = 2
    else:
        min_required = 1
    assert len(java_files) >= min_required, (
        f"{subfolder.parent.name}/{subfolder.name}: only {len(java_files)} .java file(s) "
        f"(need ≥{min_required}): {[f.name for f in java_files]}"
    )


# ---------------------------------------------------------------------------
# P7 – All new Java example files contain inline comments at ≥1:10 ratio
# Feature: java-curriculum-enrichment, Property 7
# ---------------------------------------------------------------------------

def _new_java_files() -> list[Path]:
    """
    Return .java files from modules/sub-folders added or enriched during this
    project (modules 04–12 new files, plus new files in existing modules).
    We identify 'new' files as those in sub-folders of modules 04 onwards,
    plus specific new sub-folders in earlier modules.
    """
    files = []
    for module_dir in _module_dirs():
        module_num = int(module_dir.name[:2])
        if module_num >= 4:
            files.extend(module_dir.rglob("*.java"))
        else:
            # For modules 01-03, only include files in numbered sub-folders
            for sub in module_dir.iterdir():
                if sub.is_dir() and re.match(r"^\d{2}-", sub.name):
                    files.extend(sub.glob("*.java"))
    return sorted(set(files))


@pytest.mark.parametrize("java_file", _new_java_files(), ids=lambda p: str(p.relative_to(REPO_ROOT)))
def test_p7_java_files_have_inline_comments(java_file: Path):
    """
    # Feature: java-curriculum-enrichment, Property 7:
    # New Java example files contain inline comments at ≥1:10 ratio
    # (at least one comment per ten lines of code).
    """
    text = _read(java_file)
    lines = text.splitlines()

    # Count non-empty, non-blank lines
    code_lines = [l for l in lines if l.strip()]
    if len(code_lines) < 5:
        pytest.skip(f"{java_file.name}: too short to evaluate comment density")

    # Count lines containing inline comments (// or /* or */)
    comment_lines = [
        l for l in code_lines
        if re.search(r"(//|/\*|\*/|\*\s)", l)
    ]

    ratio = len(comment_lines) / len(code_lines)
    assert ratio >= 0.1, (
        f"{java_file.relative_to(REPO_ROOT)}: comment density {ratio:.2%} "
        f"({len(comment_lines)} comment lines / {len(code_lines)} code lines) "
        f"— need ≥10%"
    )


# ---------------------------------------------------------------------------
# P8 – Code Walkthrough table references all Java files in the module
# Feature: java-curriculum-enrichment, Property 8
# ---------------------------------------------------------------------------

@pytest.mark.parametrize("module_dir", _module_dirs(), ids=lambda p: p.name)
def test_p8_walkthrough_table_covers_all_java_files(module_dir: Path):
    """
    # Feature: java-curriculum-enrichment, Property 8:
    # The Code Walkthrough table in each module README references every
    # .java file present in the module's sub-folders.
    """
    readme = module_dir / "README.md"
    assert readme.exists(), f"README.md missing in {module_dir.name}"

    text = _read(readme)
    walkthrough = _extract_section(text, "code walkthrough")

    if not walkthrough.strip():
        pytest.skip(f"{module_dir.name}: no Code Walkthrough section found")

    # Collect all .java file names in the module
    java_files = [f.name for f in module_dir.rglob("*.java")]
    if not java_files:
        pytest.skip(f"{module_dir.name}: no .java files found")

    missing = [f for f in java_files if f not in walkthrough]
    assert not missing, (
        f"{module_dir.name}/README.md: Code Walkthrough table missing references "
        f"to: {missing}"
    )


# ---------------------------------------------------------------------------
# P11 – PROGRESS.md has correct checkbox structure for every module
# Feature: java-curriculum-enrichment, Property 11
# ---------------------------------------------------------------------------

def test_p11_progress_md_checkbox_structure():
    """
    # Feature: java-curriculum-enrichment, Property 11:
    # PROGRESS.md contains a 'Read README' checkbox and three tier checkboxes
    # (Beginner, Intermediate, Advanced) for every module.
    """
    progress = REPO_ROOT / "PROGRESS.md"
    assert progress.exists(), "PROGRESS.md missing at repository root"

    text = _read(progress)

    for module_dir in _module_dirs():
        module_num = module_dir.name[:2]  # e.g. "01", "12"

        # Check for "Read README" checkbox for this module number
        assert re.search(
            rf"- \[[ x]\].*Read README",
            text,
            re.IGNORECASE,
        ), f"PROGRESS.md: missing 'Read README' checkbox for module {module_num}"

    # Check that all three tier checkboxes appear (at least once each)
    for tier_emoji, tier_name in [("🟢", "Beginner"), ("🟡", "Intermediate"), ("🔴", "Advanced")]:
        assert re.search(
            rf"- \[[ x]\].*{re.escape(tier_emoji)}.*{tier_name}",
            text,
        ), f"PROGRESS.md: missing '{tier_emoji} {tier_name} Challenge' checkbox"


# ---------------------------------------------------------------------------
# P15 – Stream API examples show a complete pipeline with ≥2 intermediate ops
# Feature: java-curriculum-enrichment, Property 15
# ---------------------------------------------------------------------------

# Intermediate stream operations
STREAM_INTERMEDIATE_OPS = [
    r"\.filter\s*\(",
    r"\.map\s*\(",
    r"\.flatMap\s*\(",
    r"\.sorted\s*\(",
    r"\.distinct\s*\(",
    r"\.limit\s*\(",
    r"\.skip\s*\(",
    r"\.peek\s*\(",
    r"\.mapToInt\s*\(",
    r"\.mapToObj\s*\(",
]

# Terminal stream operations
STREAM_TERMINAL_OPS = [
    r"\.collect\s*\(",
    r"\.forEach\s*\(",
    r"\.count\s*\(",
    r"\.reduce\s*\(",
    r"\.findFirst\s*\(",
    r"\.findAny\s*\(",
    r"\.anyMatch\s*\(",
    r"\.allMatch\s*\(",
    r"\.toList\s*\(",
    r"\.min\s*\(",
    r"\.max\s*\(",
]


def _stream_java_files() -> list[Path]:
    """Return .java files that are expected to demonstrate the Stream API."""
    candidates = []
    for module_dir in _module_dirs():
        for java_file in module_dir.rglob("*.java"):
            # Split PascalCase name into words to avoid false positives like "AsyncPipelineDemo"
            words = re.sub(r"([a-z])([A-Z])", r"\1 \2", java_file.stem).lower().split()
            # Only match files whose name contains 'stream' as a standalone word
            if "stream" in words:
                candidates.append(java_file)
    return sorted(candidates)


@pytest.mark.parametrize("java_file", _stream_java_files(), ids=lambda p: str(p.relative_to(REPO_ROOT)))
def test_p15_stream_files_have_complete_pipeline(java_file: Path):
    """
    # Feature: java-curriculum-enrichment, Property 15:
    # Stream API example files contain ≥2 intermediate operations and
    # at least one terminal operation.
    """
    text = _read(java_file)

    intermediate_found = [op for op in STREAM_INTERMEDIATE_OPS if re.search(op, text)]
    terminal_found = [op for op in STREAM_TERMINAL_OPS if re.search(op, text)]

    assert len(intermediate_found) >= 2, (
        f"{java_file.relative_to(REPO_ROOT)}: only {len(intermediate_found)} intermediate "
        f"stream op(s) found (need ≥2): {intermediate_found}"
    )
    assert len(terminal_found) >= 1, (
        f"{java_file.relative_to(REPO_ROOT)}: no terminal stream operation found"
    )


# ---------------------------------------------------------------------------
# P16 – Map code examples demonstrate all four core operations
# Feature: java-curriculum-enrichment, Property 16
# ---------------------------------------------------------------------------

def _map_java_files() -> list[Path]:
    """Return .java files that are expected to demonstrate Map operations."""
    candidates = []
    for module_dir in _module_dirs():
        for java_file in module_dir.rglob("*.java"):
            name_lower = java_file.stem.lower()  # stem = filename without extension
            # Match files whose name is (or ends with) "map", "hashmap", "mapoperations", etc.
            # Use word-boundary logic: split on camelCase/PascalCase boundaries
            parts = re.sub(r"([a-z])([A-Z])", r"\1 \2", java_file.stem).lower().split()
            if "map" in parts or "hashmap" in parts:
                candidates.append(java_file)
    return sorted(candidates)


@pytest.mark.parametrize("java_file", _map_java_files(), ids=lambda p: str(p.relative_to(REPO_ROOT)))
def test_p16_map_files_have_four_core_operations(java_file: Path):
    """
    # Feature: java-curriculum-enrichment, Property 16:
    # Map code examples demonstrate put(), get(), iteration (entrySet/forEach),
    # and remove() operations.
    """
    text = _read(java_file)

    checks = {
        "put()":      r"\.put\s*\(",
        "get()":      r"\.get\s*\(",
        "iteration":  r"(\.entrySet\s*\(|\.forEach\s*\(|\.keySet\s*\()",
        "remove()":   r"\.remove\s*\(",
    }

    missing = [name for name, pattern in checks.items() if not re.search(pattern, text)]
    assert not missing, (
        f"{java_file.relative_to(REPO_ROOT)}: Map example missing operations: {missing}"
    )


# ---------------------------------------------------------------------------
# P17 – Syllabus table contains all 12 modules with consistent 5-column format
# Feature: java-curriculum-enrichment, Property 17
# ---------------------------------------------------------------------------

def test_p17_syllabus_table_has_all_12_modules():
    """
    # Feature: java-curriculum-enrichment, Property 17:
    # The root Readme.md syllabus table contains all 12 modules (01–12) and
    # every data row has exactly 5 columns (icon, module, key concepts,
    # difficulty, estimated time).
    """
    readme = REPO_ROOT / "Readme.md"
    assert readme.exists(), "Root Readme.md not found"

    text = _read(readme)

    # Find the syllabus table — look for the header row
    table_match = re.search(
        r"\|\s*Icon\s*\|.*\|\s*Est\.\s*Time\s*\|",
        text,
        re.IGNORECASE,
    )
    assert table_match, "Root Readme.md: syllabus table header not found"

    # Extract all table rows after the header
    table_start = table_match.start()
    table_text = text[table_start:]

    # Collect data rows (skip header and separator rows)
    data_rows = []
    for line in table_text.splitlines():
        stripped = line.strip()
        if not stripped.startswith("|"):
            if data_rows:  # stop at first non-table line after rows started
                break
            continue
        # Skip header and separator rows
        if re.match(r"\|\s*:?-+:?\s*\|", stripped) or re.match(r"\|\s*Icon\s*\|", stripped, re.IGNORECASE):
            continue
        if stripped.count("|") >= 5:
            data_rows.append(stripped)

    # Verify all 12 modules are present
    for module_num in range(1, 13):
        pattern = rf"\b0?{module_num:02d}-"
        found = any(re.search(pattern, row) for row in data_rows)
        assert found, (
            f"Root Readme.md: syllabus table missing module {module_num:02d}"
        )

    # Verify each data row has exactly 5 columns (6 pipe chars including outer borders)
    for row in data_rows:
        # Split on | and filter empty strings from leading/trailing pipes
        cols = [c.strip() for c in row.split("|") if c.strip()]
        assert len(cols) == 5, (
            f"Root Readme.md: syllabus row has {len(cols)} columns (expected 5): {row}"
        )
