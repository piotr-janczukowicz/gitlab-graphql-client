package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobChunkSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSearchBlobFileTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"blameUrl\":\"x\"" + "," + "\"chunks\":[{\"matchCountInChunk\": 1}]"
            + "," + "\"fileUrl\":\"x\"" + "," + "\"language\":\"x\"" + "," + "\"matchCount\":1" + ","
            + "\"matchCountTotal\":1" + "," + "\"path\":\"x\"" + "," + "\"projectPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSearchBlobFileTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blameUrl());
        values.add(selector.chunks(GitLabSearchBlobChunkSelector::matchCountInChunk));
        values.add(selector.fileUrl());
        values.add(selector.language());
        values.add(selector.matchCount());
        values.add(selector.matchCountTotal());
        values.add(selector.path());
        values.add(selector.projectPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSearchBlobFileTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSearchBlobFileTypeSelectorImpl::new,
                GitLabSearchBlobFileTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(1), "x", "x", 1, 1, "x", "x");
    }
}
