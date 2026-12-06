package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobLineSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSearchBlobChunkSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"lines\":[{\"highlights\": [[1]]}]" + "," + "\"matchCountInChunk\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSearchBlobChunkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lines(GitLabSearchBlobLineSelector::highlights));
        values.add(selector.matchCountInChunk());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSearchBlobChunkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSearchBlobChunkSelectorImpl::new,
                GitLabSearchBlobChunkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(List.of(List.of(1))), 1);
    }
}
