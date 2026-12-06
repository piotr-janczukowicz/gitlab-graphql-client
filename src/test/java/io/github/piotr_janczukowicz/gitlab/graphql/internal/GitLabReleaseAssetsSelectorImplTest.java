package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSourceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabReleaseAssetsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + ","
            + "\"links\":{\"nodes\": [{\"directAssetPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sources\":{\"nodes\": [{\"format\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabReleaseAssetsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.links(Paging.first(1), GitLabReleaseAssetLinkSelector::directAssetPath));
        values.add(selector.sources(Paging.first(1), GitLabReleaseSourceSelector::format));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabReleaseAssetsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabReleaseAssetsSelectorImpl::new, GitLabReleaseAssetsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1, new Connection<>(List.of("x"), false, null), new Connection<>(List.of("x"), false, null));
    }
}
