package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiJobTokenScopeTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"groupAllowlistAutopopulatedIds\":[\"x\"]" + ","
            + "\"groupsAllowlist\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"groupsAllowlistCount\":1" + ","
            + "\"inboundAllowlist\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"inboundAllowlistAutopopulatedIds\":[\"x\"]" + "," + "\"inboundAllowlistCount\":1" + ","
            + "\"outboundAllowlist\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabCiJobTokenScopeTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.groupAllowlistAutopopulatedIds());
        values.add(selector.groupsAllowlist(Paging.first(1), GitLabCiJobTokenAccessibleGroupSelector::avatarUrl));
        values.add(selector.groupsAllowlistCount());
        values.add(selector.inboundAllowlist(Paging.first(1), GitLabCiJobTokenAccessibleProjectSelector::avatarUrl));
        values.add(selector.inboundAllowlistAutopopulatedIds());
        values.add(selector.inboundAllowlistCount());
        values.add(selector.outboundAllowlist(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobTokenScopeTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobTokenScopeTypeSelectorImpl::new,
                GitLabCiJobTokenScopeTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        1,
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1.5), false, null));
    }
}
